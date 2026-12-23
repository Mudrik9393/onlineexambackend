package com.exam.onlineexam.controller;

import com.exam.onlineexam.entity.ExamAttempt;
import com.exam.onlineexam.service.ExamAttemptService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/exam-attempts")
@CrossOrigin(origins = "*")
public class ExamAttemptController {

    private final ExamAttemptService attemptService;

    public ExamAttemptController(ExamAttemptService attemptService) {
        this.attemptService = attemptService;
    }

    // Start exam
    @PostMapping("/start")
    public ResponseEntity<ExamAttempt> startExam(
            @RequestParam Long studentId,
            @RequestParam Long examId) {

        ExamAttempt attempt =
                attemptService.startExam(studentId, examId);

        return new ResponseEntity<>(attempt, HttpStatus.CREATED);
    }

    // Get all attempts
    @GetMapping
    public ResponseEntity<List<ExamAttempt>> getAllAttempts() {
        return ResponseEntity.ok(
                attemptService.getAllAttempts());
    }

    // Get attempts by student
    @GetMapping("/student/{studentId}")
    public ResponseEntity<List<ExamAttempt>> getAttemptsByStudent(
            @PathVariable Long studentId) {

        return ResponseEntity.ok(
                attemptService.getAttemptsByStudent(studentId));
    }

    // Get attempts by exam
    @GetMapping("/exam/{examId}")
    public ResponseEntity<List<ExamAttempt>> getAttemptsByExam(
            @PathVariable Long examId) {

        return ResponseEntity.ok(
                attemptService.getAttemptsByExam(examId));
    }

    // Get attempt by ID
    @GetMapping("/{id}")
    public ResponseEntity<ExamAttempt> getAttemptById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                attemptService.getAttemptById(id));
    }

    // Get remaining exam time
@GetMapping("/{id}/remaining-time")
public ResponseEntity<Long> getRemainingTime(@PathVariable Long id) {

    long remainingTime = attemptService.getRemainingTime(id);

    return ResponseEntity.ok(remainingTime);
}

// Submit exam
@PostMapping("/{id}/submit")
public ResponseEntity<ExamAttempt> submitExam(@PathVariable Long id) {

    ExamAttempt attempt = attemptService.submitExam(id);

    return ResponseEntity.ok(attempt);
}

}