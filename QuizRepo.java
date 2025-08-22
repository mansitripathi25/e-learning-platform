// QuizRepo.java
package com.mansi.elearn.quiz;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface QuizRepo extends JpaRepository<Quiz, Long> {
    List<Quiz> findByCourseId(Long id);
}
