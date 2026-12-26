
package com.exam.onlineexam.service;

import com.exam.onlineexam.entity.Exam;
import com.exam.onlineexam.entity.ExamAttempt;
import com.exam.onlineexam.entity.User;
import com.exam.onlineexam.entity.StudentAnswer;
import com.exam.onlineexam.entity.Question;

import com.exam.onlineexam.repository.ExamAttemptRepository;
import com.exam.onlineexam.repository.ExamRepository;
import com.exam.onlineexam.repository.UserRepository;
import com.exam.onlineexam.repository.StudentAnswerRepository;
import com.exam.onlineexam.repository.QuestionRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.Duration;
import java.time.ZoneId;
import java.util.List;

@Service
public class ExamAttemptService {

    private static final ZoneId TANZANIA_ZONE =
            ZoneId.of("Africa/Dar_es_Salaam");

    private final ExamAttemptRepository attemptRepository;
    private final UserRepository userRepository;
    private final ExamRepository examRepository;
    private final StudentAnswerRepository answerRepository;
    private final QuestionRepository questionRepository;

    public ExamAttemptService(
            ExamAttemptRepository attemptRepository,
            UserRepository userRepository,
            ExamRepository examRepository,
            StudentAnswerRepository answerRepository,
            QuestionRepository questionRepository) {

        this.attemptRepository = attemptRepository;
        this.userRepository = userRepository;
        this.examRepository = examRepository;
        this.answerRepository = answerRepository;
        this.questionRepository = questionRepository;
    }

    // Start or resume exam
    @Transactional
    public ExamAttempt startExam(Long studentId, Long examId) {

        User student = userRepository.findById(studentId)
                .orElseThrow(() ->
                        new RuntimeException("Student not found"));

        if (student.getRole() != com.exam.onlineexam.entity.Role.STUDENT) {
            throw new RuntimeException("Only students can start exams");
        }

        Exam exam = examRepository.findById(examId)
                .orElseThrow(() ->
                        new RuntimeException("Exam not found"));

        LocalDateTime now = LocalDateTime.now(TANZANIA_ZONE);

        if (exam.getStartTime() != null &&
                now.isBefore(exam.getStartTime())) {
            throw new RuntimeException("Exam has not started yet");
        }

        if (exam.getEndTime() != null &&
                now.isAfter(exam.getEndTime())) {
            throw new RuntimeException("Exam time has ended");
        }

        List<ExamAttempt> previousAttempts =
                attemptRepository.findByStudentIdAndExamId(
                        studentId, examId);

        if (!previousAttempts.isEmpty()) {

            ExamAttempt previousAttempt = previousAttempts.get(0);

            if ("COMPLETED".equals(previousAttempt.getStatus())) {
                throw new RuntimeException(
                        "You have already completed this exam");
            }

            if ("EXPIRED".equals(previousAttempt.getStatus())) {
                throw new RuntimeException(
                        "Your exam time has expired");
            }

            LocalDateTime deadline = previousAttempt.getStartTime()
                    .plusMinutes(exam.getDurationMinutes());

            if (exam.getEndTime() != null &&
                    exam.getEndTime().isBefore(deadline)) {
                deadline = exam.getEndTime();
            }

            if (!now.isBefore(deadline)) {
                previousAttempt.setStatus("EXPIRED");
                previousAttempt.setEndTime(now);
                return attemptRepository.save(previousAttempt);
            }

            return previousAttempt;
        }

        ExamAttempt attempt = new ExamAttempt();
        attempt.setStudent(student);
        attempt.setExam(exam);
        attempt.setStartTime(now);
        attempt.setStatus("IN_PROGRESS");

        return attemptRepository.save(attempt);
    }

    // Get remaining time in seconds
    @Transactional
    public long getRemainingTime(Long attemptId) {

        ExamAttempt attempt = getAttemptById(attemptId);

        if (!"IN_PROGRESS".equals(attempt.getStatus())) {
            return 0;
        }

        LocalDateTime deadline = attempt.getStartTime()
                .plusMinutes(attempt.getExam().getDurationMinutes());

        if (attempt.getExam().getEndTime() != null &&
                attempt.getExam().getEndTime().isBefore(deadline)) {
            deadline = attempt.getExam().getEndTime();
        }

        LocalDateTime now = LocalDateTime.now(TANZANIA_ZONE);

        long remainingSeconds =
                Duration.between(now, deadline).getSeconds();

        if (remainingSeconds <= 0) {
            attempt.setStatus("EXPIRED");
            attempt.setEndTime(now);
            attemptRepository.save(attempt);
            return 0;
        }

        return remainingSeconds;
    }

    // Submit exam and calculate student score
    @Transactional
    public ExamAttempt submitExam(Long attemptId) {

        ExamAttempt attempt = getAttemptById(attemptId);

        if (!"IN_PROGRESS".equals(attempt.getStatus())) {
            throw new RuntimeException(
                    "This exam cannot be submitted");
        }

        LocalDateTime now = LocalDateTime.now(TANZANIA_ZONE);

        LocalDateTime deadline = attempt.getStartTime()
                .plusMinutes(attempt.getExam().getDurationMinutes());

        if (attempt.getExam().getEndTime() != null &&
                attempt.getExam().getEndTime().isBefore(deadline)) {
            deadline = attempt.getExam().getEndTime();
        }

        // Get all questions for this exam
        List<Question> questions =
                questionRepository.findByExamId(
                        attempt.getExam().getId());

        // Get student's saved answers
        List<StudentAnswer> answers =
                answerRepository.findByExamAttemptId(attemptId);

        int score = 0;
        int totalMarks = 0;

        // Calculate total marks from all questions
        for (Question question : questions) {

            int questionMarks = question.getMarks() == null
                    ? 0 : question.getMarks();

            totalMarks += questionMarks;
        }

        // Calculate marks for correct answers
        for (StudentAnswer answer : answers) {

            if (answer.getSelectedOption() != null &&
                    answer.getSelectedOption().isCorrectAnswer()) {

                int questionMarks =
                        answer.getQuestion().getMarks() == null
                                ? 0
                                : answer.getQuestion().getMarks();

                score += questionMarks;
            }
        }

        attempt.setScore(score);
        attempt.setTotalMarks(totalMarks);
        attempt.setEndTime(now);

        if (!now.isBefore(deadline)) {
            attempt.setStatus("EXPIRED");
        } else {
            attempt.setStatus("COMPLETED");
        }

        return attemptRepository.save(attempt);
    }

    // Get all attempts
    public List<ExamAttempt> getAllAttempts() {
        return attemptRepository.findAll();
    }

    // Get attempts by student
    public List<ExamAttempt> getAttemptsByStudent(Long studentId) {
        return attemptRepository.findByStudentId(studentId);
    }

    // Get attempts by exam
    public List<ExamAttempt> getAttemptsByExam(Long examId) {
        return attemptRepository.findByExamId(examId);
    }

    // Get attempt by ID
    public ExamAttempt getAttemptById(Long id) {
        return attemptRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Exam attempt not found"));
    }
}
