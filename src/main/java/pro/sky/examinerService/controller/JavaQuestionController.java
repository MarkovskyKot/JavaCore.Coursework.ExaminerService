package pro.sky.examinerService.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pro.sky.examinerService.domain.Question;
import pro.sky.examinerService.service.QuestionService;

import java.util.Collection;

@RestController
@RequestMapping("/exam/java")
public class JavaQuestionController {
    private final QuestionService questionService;

    public JavaQuestionController(QuestionService questionService) {
        this.questionService = questionService;
    }

    @GetMapping("/add")
    public ResponseEntity<Question> addQuestion(@RequestParam(name = "question") String question,
                                                @RequestParam(name = "answer") String answer) {
        Question newQuestion = new Question(null, question, answer);
        Question added = questionService.addQuestion(newQuestion);
        return ResponseEntity.ok(added);
    }

    @GetMapping("/delete/{id}")
    public ResponseEntity<Question> removeQuestion(@PathVariable Long id) {
        Question removed = questionService.removeQuestion(id);
        return ResponseEntity.ok(removed);
    }

    @GetMapping("/find/{id}")
    public ResponseEntity<Question> getQuestionById(@PathVariable Long id) {
        return questionService.findQuestionById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    public ResponseEntity<Collection<Question>> qetAllQuestions() {
        return ResponseEntity.ok(questionService.qetAllQuestions());
    }
}
