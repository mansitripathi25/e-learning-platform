// SubmissionRepo.java
package com.mansi.elearn.quiz;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;
public interface SubmissionRepo extends JpaRepository<Submission, Long> {
    Optional<Submission> findByQuizIdAndStudentId(Long qId, Long sId);
    List<Submission> findByStudentId(Long id);
}
