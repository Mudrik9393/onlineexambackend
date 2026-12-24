package com.exam.onlineexam.controller;

import com.exam.onlineexam.entity.StudentAnswer;
import com.exam.onlineexam.dto.AnswerReviewResponse;
import com.exam.onlineexam.dto.StudentAnswerResponse;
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

    @PostMapping("/save")
    public ResponseEntity<StudentAnswerResponse> saveAnswer(
            @RequestParam Long attemptId,
            @RequestParam Long questionId,
            @RequestParam Long optionId) {

        StudentAnswer answer = answerService.saveAnswer(
                attemptId, questionId, optionId
        );

        StudentAnswerResponse response = new StudentAnswerResponse(
                answer.getQuestion().getId(),
                answer.getSelectedOption() == null
                        ? null
                        : answer.getSelectedOption().getId()
        );

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/attempt/{attemptId}")
    public ResponseEntity<List<StudentAnswerResponse>> getAnswersByAttempt(
            @PathVariable Long attemptId) {

        List<StudentAnswerResponse> responses =
                answerService.getAnswersByAttempt(attemptId)
                        .stream()
                        .map(answer -> new StudentAnswerResponse(
                                answer.getQuestion().getId(),
                                answer.getSelectedOption() == null
                                        ? null
                                        : answer.getSelectedOption().getId()
                        ))
                        .toList();

        return ResponseEntity.ok(responses);
    }

    @GetMapping("/review/{attemptId}")
    public ResponseEntity<List<AnswerReviewResponse>> reviewAnswers(
            @PathVariable Long attemptId) {

        return ResponseEntity.ok(
                answerService.reviewAnswers(attemptId)
        );
    }
}