package com.mansi.elearn.course;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CourseRepo extends JpaRepository<Course, Long> {
    List<Course> findByInstructorId(Long id);
}
