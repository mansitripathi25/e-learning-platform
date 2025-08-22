package com.mansi.elearn.course;

import com.mansi.elearn.user.User;
import com.mansi.elearn.user.UserRepo;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/courses")
public class CourseController {

    private final CourseRepo courseRepo;
    private final UserRepo userRepo;
    private final EnrollmentRepo enrollRepo;
    private final LectureRepo lectureRepo;

    public CourseController(CourseRepo courseRepo, UserRepo userRepo,
                            EnrollmentRepo enrollRepo, LectureRepo lectureRepo) {
        this.courseRepo = courseRepo;
        this.userRepo = userRepo;
        this.enrollRepo = enrollRepo;
        this.lectureRepo = lectureRepo;
    }

    @GetMapping
    public List<Course> all() { return courseRepo.findAll(); }

    @PostMapping("/create")
    @PreAuthorize("hasRole('INSTRUCTOR')")
    public Course create(@RequestBody Map<String,String> body, Authentication auth){
        User user = userRepo.findByEmail(auth.getName()).orElseThrow();
        Course c = new Course();
        c.setTitle(body.get("title"));
        c.setDescription(body.get("description"));
        c.setInstructor(user);
        return courseRepo.save(c);
    }

    @PostMapping("/{id}/enroll")
    @PreAuthorize("hasRole('STUDENT')")
    public ResponseEntity<?> enroll(@PathVariable Long id, Authentication auth){
        User student = userRepo.findByEmail(auth.getName()).orElseThrow();
        if (enrollRepo.existsByStudentIdAndCourseId(student.getId(), id))
            return ResponseEntity.ok("Already enrolled");
        Course c = courseRepo.findById(id).orElseThrow();
        Enrollment e = new Enrollment();
        e.setStudent(student);
        e.setCourse(c);
        enrollRepo.save(e);
        return ResponseEntity.ok("Enrolled");
    }

    @PostMapping("/{id}/lectures")
    @PreAuthorize("hasRole('INSTRUCTOR')")
    public Lecture addLecture(@PathVariable Long id, @RequestBody Map<String,String> b){
        Course c = courseRepo.findById(id).orElseThrow();
        Lecture lec = new Lecture();
        lec.setTitle(b.get("title"));
        lec.setType(b.getOrDefault("type","YOUTUBE"));
        lec.setUrlOrPath(b.get("urlOrPath"));
        lec.setCourse(c);
        return lectureRepo.save(lec);
    }

    @GetMapping("/{id}")
    public Course one(@PathVariable Long id){ return courseRepo.findById(id).orElseThrow(); }
}
