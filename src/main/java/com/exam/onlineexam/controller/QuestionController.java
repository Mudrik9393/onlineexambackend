
package com.exam.onlineexam.controller;

import com.exam.onlineexam.entity.Question;
import com.exam.onlineexam.service.QuestionService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/questions")
@CrossOrigin(origins = "*")
public class QuestionController {

    private final QuestionService questionService;

    public QuestionController(QuestionService questionService) {
        this.questionService = questionService;
    }

    // Add question
    @PostMapping
    public ResponseEntity<Question> addQuestion(
            @RequestBody Question question) {

        Question savedQuestion = questionService.addQuestion(question);

        return new ResponseEntity<>(savedQuestion, HttpStatus.CREATED);
    }

    // Get all questions
    @GetMapping
    public ResponseEntity<List<Question>> getAllQuestions() {

        return ResponseEntity.ok(questionService.getAllQuestions());
    }

    // Get questions by exam ID
    @GetMapping("/exam/{examId}")
    public ResponseEntity<List<Question>> getQuestionsByExam(
            @PathVariable Long examId) {

        return ResponseEntity.ok(
                questionService.getQuestionsByExam(examId)
        );
    }

    // Get question by ID
    @GetMapping("/{id}")
    public ResponseEntity<Question> getQuestionById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                questionService.getQuestionById(id)
        );
    }

    // Update question
    @PutMapping("/{id}")
    public ResponseEntity<Question> updateQuestion(
            @PathVariable Long id,
            @RequestBody Question question) {

        return ResponseEntity.ok(
                questionService.updateQuestion(id, question)
        );
    }

    // Delete question
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteQuestion(
            @PathVariable Long id) {

        questionService.deleteQuestion(id);

        return ResponseEntity.ok("Question deleted successfully");
    }
}

