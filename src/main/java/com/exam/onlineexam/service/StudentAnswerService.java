
package com.exam.onlineexam.service;

import com.exam.onlineexam.entity.*;
import com.exam.onlineexam.repository.*;
import com.exam.onlineexam.dto.AnswerReviewResponse;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.ArrayList;

@Service
public class StudentAnswerService {

    private final StudentAnswerRepository answerRepository;
    private final ExamAttemptRepository attemptRepository;
    private final QuestionRepository questionRepository;
    private final OptionRepository optionRepository;

    public StudentAnswerService(
            StudentAnswerRepository answerRepository,
            ExamAttemptRepository attemptRepository,
            QuestionRepository questionRepository,
            OptionRepository optionRepository) {

        this.answerRepository = answerRepository;
        this.attemptRepository = attemptRepository;
        this.questionRepository = questionRepository;
        this.optionRepository = optionRepository;
    }

    // Save or update student answer
    @Transactional
    public StudentAnswer saveAnswer(
            Long attemptId,
            Long questionId,
            Long optionId) {

        ExamAttempt attempt = attemptRepository.findById(attemptId)
                .orElseThrow(() ->
                        new RuntimeException("Exam attempt not found"));

        if (!"IN_PROGRESS".equals(attempt.getStatus())) {
            throw new RuntimeException("This exam is not active");
        }

        // Check remaining time
        LocalDateTime deadline = attempt.getStartTime()
                .plusMinutes(attempt.getExam().getDurationMinutes());

        if (!LocalDateTime.now().isBefore(deadline)) {
            attempt.setStatus("EXPIRED");
            attempt.setEndTime(LocalDateTime.now());
            attemptRepository.save(attempt);

            throw new RuntimeException("Exam time has expired");
        }

        Question question = questionRepository.findById(questionId)
                .orElseThrow(() ->
                        new RuntimeException("Question not found"));

        // Ensure question belongs to this exam
        if (!question.getExam().getId()
                .equals(attempt.getExam().getId())) {
            throw new RuntimeException(
                    "Question does not belong to this exam");
        }

        Option option = optionRepository.findById(optionId)
                .orElseThrow(() ->
                        new RuntimeException("Option not found"));

        // Ensure option belongs to this question
        if (!option.getQuestion().getId().equals(questionId)) {
            throw new RuntimeException(
                    "Selected option does not belong to this question");
        }

        // Check whether student already answered this question
        StudentAnswer answer = answerRepository
                .findByExamAttemptIdAndQuestionId(
                        attemptId, questionId)
                .orElse(new StudentAnswer());

        answer.setExamAttempt(attempt);
        answer.setQuestion(question);
        answer.setSelectedOption(option);
        answer.setAnsweredAt(LocalDateTime.now());

        return answerRepository.save(answer);
    }

    // Get all answers for an attempt
    public List<StudentAnswer> getAnswersByAttempt(Long attemptId) {

        return answerRepository.findByExamAttemptId(attemptId);
    }

    // Review answers after exam submission
    public List<AnswerReviewResponse> reviewAnswers(Long attemptId) {

        ExamAttempt attempt = attemptRepository.findById(attemptId)
                .orElseThrow(() ->
                        new RuntimeException("Exam attempt not found"));

        if ("IN_PROGRESS".equals(attempt.getStatus())) {
            throw new RuntimeException(
                    "You cannot review answers before submitting the exam");
        }

        List<Question> questions =
                questionRepository.findByExamId(
                        attempt.getExam().getId());

        List<AnswerReviewResponse> reviewList = new ArrayList<>();

        for (Question question : questions) {

            StudentAnswer studentAnswer = answerRepository
                    .findByExamAttemptIdAndQuestionId(
                            attemptId, question.getId())
                    .orElse(null);

            List<Option> options =
                    optionRepository.findByQuestionId(question.getId());

            Option correctOption = options.stream()
                    .filter(Option::isCorrectAnswer)
                    .findFirst()
                    .orElse(null);

            Option selectedOption = studentAnswer == null
                    ? null
                    : studentAnswer.getSelectedOption();

            boolean correct = selectedOption != null
                    && selectedOption.isCorrectAnswer();

            AnswerReviewResponse response = new AnswerReviewResponse(
                    question.getId(),
                    question.getQuestionText(),

                    selectedOption == null ? null
                            : selectedOption.getOptionLabel(),

                    selectedOption == null ? null
                            : selectedOption.getOptionText(),

                    correctOption == null ? null
                            : correctOption.getOptionLabel(),

                    correctOption == null ? null
                            : correctOption.getOptionText(),

                    correct
            );

            reviewList.add(response);
        }

        return reviewList;
    }
}
