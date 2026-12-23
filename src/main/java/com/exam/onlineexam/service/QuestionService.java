
package com.exam.onlineexam.service;

import com.exam.onlineexam.entity.Exam;
import com.exam.onlineexam.entity.Question;
import com.exam.onlineexam.repository.ExamRepository;
import com.exam.onlineexam.repository.QuestionRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuestionService {

    private final QuestionRepository questionRepository;
    private final ExamRepository examRepository;

    public QuestionService(
            QuestionRepository questionRepository,
            ExamRepository examRepository) {

        this.questionRepository = questionRepository;
        this.examRepository = examRepository;
    }

    // Add new question
    public Question addQuestion(Question question) {

        Long examId = question.getExam().getId();

        Exam exam = examRepository.findById(examId)
                .orElseThrow(() -> new RuntimeException("Exam not found"));

        question.setExam(exam);

        return questionRepository.save(question);
    }

    // Get all questions
    public List<Question> getAllQuestions() {
        return questionRepository.findAll();
    }

    // Get questions by exam ID
    public List<Question> getQuestionsByExam(Long examId) {

        return questionRepository.findByExamId(examId);
    }

    // Get question by ID
    public Question getQuestionById(Long id) {

        return questionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Question not found"));
    }

    // Update question
    public Question updateQuestion(Long id, Question updatedQuestion) {

        Question question = getQuestionById(id);

        question.setQuestionText(updatedQuestion.getQuestionText());
        question.setMarks(updatedQuestion.getMarks());

        return questionRepository.save(question);
    }

    // Delete question
    public void deleteQuestion(Long id) {

        Question question = getQuestionById(id);

        questionRepository.delete(question);
    }
}
