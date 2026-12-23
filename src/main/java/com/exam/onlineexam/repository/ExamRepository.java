
package com.exam.onlineexam.repository;

import com.exam.onlineexam.entity.Exam;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ExamRepository extends JpaRepository<Exam, Long> {

    boolean existsByExamTitle(String examTitle);

}
