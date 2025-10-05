package pro.sky.examinerService.service;

import org.springframework.stereotype.Service;
import pro.sky.examinerService.domain.Question;
import pro.sky.examinerService.exception.ExamException;

import java.util.Collection;
import java.util.HashSet;
import java.util.Set;

@Service
public class ExaminerServiceImpl implements ExaminerService {
    private final QuestionService questionService;

    public ExaminerServiceImpl(QuestionService questionService) {
        this.questionService = questionService;
    }

    public String showGreeting() {
        return "Welcome to the exam!";
    }

    @Override
    public Collection<Question> getQuestions(int amount) {
        Collection<Question> allQuestions = new HashSet<>(questionService.qetAllQuestions());
        if (amount > allQuestions.size()) {
            throw new ExamException("Requested amount (" + amount + ") exceeds available questions (" + allQuestions.size() + ")");
        }
        Set<Question> result = new HashSet<>();
        while (result.size() < amount) {
            Question randomQuestion = questionService.getRandomQuestions();
            result.add(randomQuestion);
        }
        return result;
    }
}
