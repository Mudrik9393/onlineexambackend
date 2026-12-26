
package com.exam.onlineexam.controller;

import com.exam.onlineexam.dto.ExamAttemptResponse;
import com.exam.onlineexam.entity.ExamAttempt;
import com.exam.onlineexam.service.ExamAttemptService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/exam-attempts")
@CrossOrigin(origins = "*")
public class ExamAttemptController {

    private final ExamAttemptService attemptService;

    public ExamAttemptController(ExamAttemptService attemptService) {
        this.attemptService = attemptService;
    }

    // Convert Entity to safe DTO
    private ExamAttemptResponse convertToDTO(ExamAttempt attempt) {

        ExamAttemptResponse.SubjectInfo subjectInfo =
                new ExamAttemptResponse.SubjectInfo(
                        attempt.getExam().getSubject().getId(),
                        attempt.getExam().getSubject().getSubjectName()
                );

        ExamAttemptResponse.ExamInfo examInfo =
                new ExamAttemptResponse.ExamInfo(
                        attempt.getExam().getId(),
                        attempt.getExam().getExamTitle(),
                        attempt.getExam().getDescription(),
                        attempt.getExam().getDurationMinutes(),
                        attempt.getExam().getStartTime(),
                        attempt.getExam().getEndTime(),
                        subjectInfo
                );

        return new ExamAttemptResponse(
                attempt.getId(),
                examInfo,
                attempt.getStartTime(),
                attempt.getEndTime(),
                attempt.getScore(),
                attempt.getTotalMarks(),
                attempt.getStatus()
        );
    }

    // Start exam
    @PostMapping("/start")
    public ResponseEntity<ExamAttemptResponse> startExam(
            @RequestParam Long studentId,
            @RequestParam Long examId) {

        ExamAttempt attempt =
                attemptService.startExam(studentId, examId);

        return new ResponseEntity<>(
                convertToDTO(attempt),
                HttpStatus.CREATED
        );
    }

    // Get all attempts
    @GetMapping
    public ResponseEntity<List<ExamAttemptResponse>> getAllAttempts() {

        List<ExamAttemptResponse> attempts =
                attemptService.getAllAttempts()
                        .stream()
                        .map(this::convertToDTO)
                        .collect(Collectors.toList());

        return ResponseEntity.ok(attempts);
    }

    // Get attempts by student
    @GetMapping("/student/{studentId}")
    public ResponseEntity<List<ExamAttemptResponse>> getAttemptsByStudent(
            @PathVariable Long studentId) {

        List<ExamAttemptResponse> attempts =
                attemptService.getAttemptsByStudent(studentId)
                        .stream()
                        .map(this::convertToDTO)
                        .collect(Collectors.toList());

        return ResponseEntity.ok(attempts);
    }

    // Get attempts by exam
    @GetMapping("/exam/{examId}")
    public ResponseEntity<List<ExamAttemptResponse>> getAttemptsByExam(
            @PathVariable Long examId) {

        List<ExamAttemptResponse> attempts =
                attemptService.getAttemptsByExam(examId)
                        .stream()
                        .map(this::convertToDTO)
                        .collect(Collectors.toList());

        return ResponseEntity.ok(attempts);
    }

    // Get attempt by ID
    @GetMapping("/{id}")
    public ResponseEntity<ExamAttemptResponse> getAttemptById(
            @PathVariable Long id) {

        ExamAttempt attempt = attemptService.getAttemptById(id);

        return ResponseEntity.ok(convertToDTO(attempt));
    }

    // Get remaining exam time
    @GetMapping("/{id}/remaining-time")
    public ResponseEntity<Long> getRemainingTime(@PathVariable Long id) {

        long remainingTime = attemptService.getRemainingTime(id);

        return ResponseEntity.ok(remainingTime);
    }

    // Submit exam
    @PostMapping("/{id}/submit")
    public ResponseEntity<ExamAttemptResponse> submitExam(
            @PathVariable Long id) {

        ExamAttempt attempt = attemptService.submitExam(id);

        return ResponseEntity.ok(convertToDTO(attempt));
    }

    // Get results and ranking by exam
@GetMapping("/results/exam/{examId}")
public ResponseEntity<List<com.exam.onlineexam.dto.ResultResponse>> getResultsByExam(
        @PathVariable Long examId) {

    List<com.exam.onlineexam.dto.ResultResponse> results =
            attemptService.getResultsByExam(examId);

    return ResponseEntity.ok(results);
}

}
