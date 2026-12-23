
package com.exam.onlineexam.controller;

import com.exam.onlineexam.entity.StudentAnswer;
import com.exam.onlineexam.dto.AnswerReviewResponse;
import com.exam.onlineexam.service.StudentAnswerService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/student-answers")
@CrossOrigin(origins = "*")
public class StudentAnswerController {

    private final StudentAnswerService answerService;

    public StudentAnswerController(StudentAnswerService answerService) {
        this.answerService = answerService;
    }

    // Save or update student answer
    @PostMapping("/save")
    public ResponseEntity<StudentAnswer> saveAnswer(
            @RequestParam Long attemptId,
            @RequestParam Long questionId,
            @RequestParam Long optionId) {

        StudentAnswer answer = answerService.saveAnswer(
                attemptId, questionId, optionId);

        return new ResponseEntity<>(answer, HttpStatus.CREATED);
    }

    // Get all answers for an attempt
    @GetMapping("/attempt/{attemptId}")
    public ResponseEntity<List<StudentAnswer>> getAnswersByAttempt(
            @PathVariable Long attemptId) {

        return ResponseEntity.ok(
                answerService.getAnswersByAttempt(attemptId));
    }

    // Review answers after exam submission
    @GetMapping("/review/{attemptId}")
    public ResponseEntity<List<AnswerReviewResponse>> reviewAnswers(
            @PathVariable Long attemptId) {

        return ResponseEntity.ok(
                answerService.reviewAnswers(attemptId));
    }
}
