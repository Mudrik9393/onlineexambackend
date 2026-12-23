
package com.exam.onlineexam.controller;

import com.exam.onlineexam.entity.Exam;
import com.exam.onlineexam.service.ExamService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/exams")
@CrossOrigin(origins = "*")
public class ExamController {

    private final ExamService examService;

    public ExamController(ExamService examService) {
        this.examService = examService;
    }

    // Create exam
    @PostMapping
    public ResponseEntity<Exam> createExam(@RequestBody Exam exam) {

        Exam savedExam = examService.createExam(exam);

        return new ResponseEntity<>(savedExam, HttpStatus.CREATED);
    }

    // Get all exams
    @GetMapping
    public ResponseEntity<List<Exam>> getAllExams() {

        return ResponseEntity.ok(examService.getAllExams());
    }

    // Get exam by ID
    @GetMapping("/{id}")
    public ResponseEntity<Exam> getExamById(@PathVariable Long id) {

        return ResponseEntity.ok(examService.getExamById(id));
    }

    // Update exam
    @PutMapping("/{id}")
    public ResponseEntity<Exam> updateExam(
            @PathVariable Long id,
            @RequestBody Exam exam) {

        return ResponseEntity.ok(
                examService.updateExam(id, exam)
        );
    }

    // Delete exam
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteExam(@PathVariable Long id) {

        examService.deleteExam(id);

        return ResponseEntity.ok("Exam deleted successfully");
    }
}
