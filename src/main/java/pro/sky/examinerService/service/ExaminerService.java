package pro.sky.examinerService.service;

import pro.sky.examinerService.domain.Question;

import java.util.Collection;

public interface ExaminerService {
    String showGreeting();
    Collection<Question> getQuestions(int amount);
}
