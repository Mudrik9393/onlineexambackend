package com.exam.onlineexam.controller;

import com.exam.onlineexam.entity.Option;
import com.exam.onlineexam.service.OptionService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/options")
@CrossOrigin(origins = "*")
public class OptionController {

    private final OptionService optionService;

    public OptionController(OptionService optionService) {
        this.optionService = optionService;
    }

    // Add option
    @PostMapping
    public ResponseEntity<Option> addOption(@RequestBody Option option) {
        Option savedOption = optionService.addOption(option);
        return new ResponseEntity<>(savedOption, HttpStatus.CREATED);
    }

    // Get all options
    @GetMapping
    public ResponseEntity<List<Option>> getAllOptions() {
        return ResponseEntity.ok(optionService.getAllOptions());
    }

    // Get options by question
    @GetMapping("/question/{questionId}")
    public ResponseEntity<List<Option>> getOptionsByQuestion(
            @PathVariable Long questionId) {

        return ResponseEntity.ok(
                optionService.getOptionsByQuestion(questionId));
    }

    // Get option by ID
    @GetMapping("/{id}")
    public ResponseEntity<Option> getOptionById(@PathVariable Long id) {
        return ResponseEntity.ok(optionService.getOptionById(id));
    }

    // Update option
    @PutMapping("/{id}")
    public ResponseEntity<Option> updateOption(
            @PathVariable Long id,
            @RequestBody Option option) {

        return ResponseEntity.ok(
                optionService.updateOption(id, option));
    }

    // Delete option
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteOption(@PathVariable Long id) {
        optionService.deleteOption(id);
        return ResponseEntity.ok("Option deleted successfully");
    }
}