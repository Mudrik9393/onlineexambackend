package com.exam.onlineexam.dto;

public class AnswerReviewResponse {

    private Long questionId;
    private String questionText;

    private String selectedOptionLabel;
    private String selectedOptionText;

    private String correctOptionLabel;
    private String correctOptionText;

    private boolean correct;

    public AnswerReviewResponse(
            Long questionId,
            String questionText,
            String selectedOptionLabel,
            String selectedOptionText,
            String correctOptionLabel,
            String correctOptionText,
            boolean correct) {

        this.questionId = questionId;
        this.questionText = questionText;
        this.selectedOptionLabel = selectedOptionLabel;
        this.selectedOptionText = selectedOptionText;
        this.correctOptionLabel = correctOptionLabel;
        this.correctOptionText = correctOptionText;
        this.correct = correct;
    }

    public Long getQuestionId() {
        return questionId;
    }

    public String getQuestionText() {
        return questionText;
    }

    public String getSelectedOptionLabel() {
        return selectedOptionLabel;
    }

    public String getSelectedOptionText() {
        return selectedOptionText;
    }

    public String getCorrectOptionLabel() {
        return correctOptionLabel;
    }

    public String getCorrectOptionText() {
        return correctOptionText;
    }

    public boolean isCorrect() {
        return correct;
    }
}