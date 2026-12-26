
package com.exam.onlineexam.dto;

public class ResultResponse {

    private Long attemptId;
    private Long studentId;
    private String studentName;
    private Long examId;
    private String examTitle;
    private Integer score;
    private Integer totalMarks;
    private Double percentage;
    private String result;
    private String status;
    private Integer rank;

    public ResultResponse(
            Long attemptId,
            Long studentId,
            String studentName,
            Long examId,
            String examTitle,
            Integer score,
            Integer totalMarks,
            Double percentage,
            String result,
            String status,
            Integer rank) {

        this.attemptId = attemptId;
        this.studentId = studentId;
        this.studentName = studentName;
        this.examId = examId;
        this.examTitle = examTitle;
        this.score = score;
        this.totalMarks = totalMarks;
        this.percentage = percentage;
        this.result = result;
        this.status = status;
        this.rank = rank;
    }

    public Long getAttemptId() { return attemptId; }
    public Long getStudentId() { return studentId; }
    public String getStudentName() { return studentName; }
    public Long getExamId() { return examId; }
    public String getExamTitle() { return examTitle; }
    public Integer getScore() { return score; }
    public Integer getTotalMarks() { return totalMarks; }
    public Double getPercentage() { return percentage; }
    public String getResult() { return result; }
    public String getStatus() { return status; }
    public Integer getRank() { return rank; }
}
