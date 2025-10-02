package pro.sky.examinerService.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pro.sky.examinerService.domain.Question;
import pro.sky.examinerService.service.ExaminerService;

import java.util.Collection;

@RestController
@RequestMapping("/exam")
public class ExamController {
    private final ExaminerService examinerService;

    public ExamController(ExaminerService examinerService) {
        this.examinerService = examinerService;
    }

    @GetMapping
    public String showGreeting() {
        return examinerService.showGreeting();
    }

    @GetMapping("/get/{amount}")
    public ResponseEntity<Collection<Question>> getQuestions(@PathVariable int amount) {
        if (amount <= 0) {
            return ResponseEntity.badRequest().build();
        }
        Collection<Question> questions = examinerService.getQuestions(amount);
        return ResponseEntity.ok(questions);
    }
}
