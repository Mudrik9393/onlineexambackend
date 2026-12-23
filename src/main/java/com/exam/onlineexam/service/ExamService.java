
package com.exam.onlineexam.service;

import com.exam.onlineexam.entity.Exam;
import com.exam.onlineexam.entity.Subject;
import com.exam.onlineexam.repository.ExamRepository;
import com.exam.onlineexam.repository.SubjectRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ExamService {

    private final ExamRepository examRepository;
    private final SubjectRepository subjectRepository;

    public ExamService(
            ExamRepository examRepository,
            SubjectRepository subjectRepository) {

        this.examRepository = examRepository;
        this.subjectRepository = subjectRepository;
    }

    // Create new exam
    public Exam createExam(Exam exam) {

        if (examRepository.existsByExamTitle(exam.getExamTitle())) {
            throw new RuntimeException("Exam title already exists");
        }

        Long subjectId = exam.getSubject().getId();

        Subject subject = subjectRepository.findById(subjectId)
                .orElseThrow(() -> new RuntimeException("Subject not found"));

        exam.setSubject(subject);

        return examRepository.save(exam);
    }

    // Get all exams
    public List<Exam> getAllExams() {
        return examRepository.findAll();
    }

    // Get exam by ID
    public Exam getExamById(Long id) {
        return examRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Exam not found"));
    }

    // Update exam
    public Exam updateExam(Long id, Exam updatedExam) {

        Exam exam = getExamById(id);

        exam.setExamTitle(updatedExam.getExamTitle());
        exam.setDescription(updatedExam.getDescription());
        exam.setDurationMinutes(updatedExam.getDurationMinutes());
        exam.setStartTime(updatedExam.getStartTime());
        exam.setEndTime(updatedExam.getEndTime());

        Long subjectId = updatedExam.getSubject().getId();

        Subject subject = subjectRepository.findById(subjectId)
                .orElseThrow(() -> new RuntimeException("Subject not found"));

        exam.setSubject(subject);

        return examRepository.save(exam);
    }

    // Delete exam
    public void deleteExam(Long id) {

        Exam exam = getExamById(id);

        examRepository.delete(exam);
    }
}
