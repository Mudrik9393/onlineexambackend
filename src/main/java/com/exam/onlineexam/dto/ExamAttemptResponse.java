
package com.exam.onlineexam.dto;

import java.time.LocalDateTime;

public class ExamAttemptResponse {

    private Long id;
    private ExamInfo exam;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private Integer score;
    private Integer totalMarks;
    private String status;

    public ExamAttemptResponse(
            Long id,
            ExamInfo exam,
            LocalDateTime startTime,
            LocalDateTime endTime,
            Integer score,
            Integer totalMarks,
            String status) {

        this.id = id;
        this.exam = exam;
        this.startTime = startTime;
        this.endTime = endTime;
        this.score = score;
        this.totalMarks = totalMarks;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public ExamInfo getExam() {
        return exam;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    public Integer getScore() {
        return score;
    }

    public Integer getTotalMarks() {
        return totalMarks;
    }

    public String getStatus() {
        return status;
    }

    public static class ExamInfo {

        private Long id;
        private String examTitle;
        private String description;
        private Integer durationMinutes;
        private LocalDateTime startTime;
        private LocalDateTime endTime;
        private SubjectInfo subject;

        public ExamInfo(
                Long id,
                String examTitle,
                String description,
                Integer durationMinutes,
                LocalDateTime startTime,
                LocalDateTime endTime,
                SubjectInfo subject) {

            this.id = id;
            this.examTitle = examTitle;
            this.description = description;
            this.durationMinutes = durationMinutes;
            this.startTime = startTime;
            this.endTime = endTime;
            this.subject = subject;
        }

        public Long getId() {
            return id;
        }

        public String getExamTitle() {
            return examTitle;
        }

        public String getDescription() {
            return description;
        }

        public Integer getDurationMinutes() {
            return durationMinutes;
        }

        public LocalDateTime getStartTime() {
            return startTime;
        }

        public LocalDateTime getEndTime() {
            return endTime;
        }

        public SubjectInfo getSubject() {
            return subject;
        }
    }

    public static class SubjectInfo {

        private Long id;
        private String subjectName;

        public SubjectInfo(Long id, String subjectName) {
            this.id = id;
            this.subjectName = subjectName;
        }

        public Long getId() {
            return id;
        }

        public String getSubjectName() {
            return subjectName;
        }
    }
}
