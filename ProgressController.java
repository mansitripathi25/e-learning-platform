package com.mansi.elearn.progress;

import com.mansi.elearn.quiz.Submission;
import com.mansi.elearn.quiz.SubmissionRepo;
import com.mansi.elearn.user.UserRepo;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.core.Authentication;

import java.util.List;

@RestController
@RequestMapping("/api/progress")
public class ProgressController {

    private final SubmissionRepo subRepo;
    private final UserRepo userRepo;

    public ProgressController(SubmissionRepo subRepo, UserRepo userRepo) {
        this.subRepo = subRepo;
        this.userRepo = userRepo;
    }

    @GetMapping("/me")
    public List<Submission> my(Authentication auth){
        var u = userRepo.findByEmail(auth.getName()).orElseThrow();
        return subRepo.findByStudentId(u.getId());
    }
}
