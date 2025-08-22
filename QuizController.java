package com.mansi.elearn.quiz;

import com.mansi.elearn.course.Course;
import com.mansi.elearn.course.CourseRepo;
import com.mansi.elearn.user.User;
import com.mansi.elearn.user.UserRepo;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/quiz")
public class QuizController {

    private final QuizRepo quizRepo;
    private final CourseRepo courseRepo;
    private final QuestionRepo questionRepo;
    private final OptionRepo optionRepo;
    private final SubmissionRepo submissionRepo;
    private final UserRepo userRepo;

    public QuizController(QuizRepo quizRepo, CourseRepo courseRepo, QuestionRepo questionRepo,
                          OptionRepo optionRepo, SubmissionRepo submissionRepo, UserRepo userRepo) {
        this.quizRepo = quizRepo;
        this.courseRepo = courseRepo;
        this.questionRepo = questionRepo;
        this.optionRepo = optionRepo;
        this.submissionRepo = submissionRepo;
        this.userRepo = userRepo;
    }

    @PostMapping("/create/{courseId}")
    @PreAuthorize("hasRole('INSTRUCTOR')")
    public Quiz create(@PathVariable Long courseId, @RequestBody Map<String,Object> body){
        Course c = courseRepo.findById(courseId).orElseThrow();
        Quiz q = new Quiz();
        q.setTitle((String) body.get("title"));
        q.setCourse(c);
        q = quizRepo.save(q);

        List<Map<String,Object>> qs = (List<Map<String,Object>>) body.get("questions");
        for (Map<String,Object> qq : qs) {
            Question question = new Question();
            question.setText((String) qq.get("text"));
            question.setQuiz(q);
            question = questionRepo.save(question);

            List<Map<String,Object>> opts = (List<Map<String,Object>>) qq.get("options");
            Long correctId = null;
            for (Map<String,Object> oo : opts) {
                Option op = new Option();
                op.setText((String) oo.get("text"));
                op.setQuestion(question);
                op = optionRepo.save(op);
                Object corr = oo.get("correct");
                if (corr instanceof Boolean && ((Boolean) corr)) correctId = op.getId();
            }
            question.setCorrectOptionId(correctId);
            questionRepo.save(question);
        }
        return q;
    }

    @GetMapping("/by-course/{courseId}")
    public List<Quiz> byCourse(@PathVariable Long courseId){
        return quizRepo.findByCourseId(courseId);
    }

    @PostMapping("/submit/{quizId}")
    @PreAuthorize("hasRole('STUDENT')")
    public Submission submit(@PathVariable Long quizId, @RequestBody Map<String,Long> answers, Authentication auth){
        User user = userRepo.findByEmail(auth.getName()).orElseThrow();
        Quiz quiz = quizRepo.findById(quizId).orElseThrow();

        int total = quiz.getQuestions().size();
        int score = 0;

        for (Question que : quiz.getQuestions()) {
            Long chosen = answers.getOrDefault("q_"+que.getId(), -1L);
            if (Objects.equals(chosen, que.getCorrectOptionId())) score++;
        }

        Submission sub = submissionRepo.findByQuizIdAndStudentId(quizId, user.getId())
                .orElseGet(Submission::new);
        sub.setQuiz(quiz);
        sub.setStudent(user);
        sub.setTotal(total);
        sub.setScore(score);

        return submissionRepo.save(sub);
    }
}
