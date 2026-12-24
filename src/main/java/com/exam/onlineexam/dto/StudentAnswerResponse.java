
package com.exam.onlineexam.dto;

public class StudentAnswerResponse {

    private Long questionId;
    private Long optionId;

    public StudentAnswerResponse(Long questionId, Long optionId) {
        this.questionId = questionId;
        this.optionId = optionId;
    }

    public Long getQuestionId() {
        return questionId;
    }

    public Long getOptionId() {
        return optionId;
    }
}
