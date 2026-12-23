package com.exam.onlineexam.repository;

import com.exam.onlineexam.entity.ExamAttempt;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ExamAttemptRepository extends JpaRepository<ExamAttempt, Long> {

    List<ExamAttempt> findByStudentId(Long studentId);

    List<ExamAttempt> findByExamId(Long examId);

    List<ExamAttempt> findByStudentIdAndExamId(Long studentId, Long examId);

    Optional<ExamAttempt> findByStudentIdAndExamIdAndStatus(
            Long studentId,
            Long examId,
            String status
    );

    boolean existsByStudentIdAndExamId(Long studentId, Long examId);
}