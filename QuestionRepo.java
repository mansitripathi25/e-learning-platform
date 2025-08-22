// QuestionRepo.java
package com.mansi.elearn.quiz;
import org.springframework.data.jpa.repository.JpaRepository;
public interface QuestionRepo extends JpaRepository<Question, Long> {}
