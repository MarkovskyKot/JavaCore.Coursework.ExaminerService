package pro.sky.examinerService.service;

import pro.sky.examinerService.domain.Question;

import java.util.Collection;
import java.util.Optional;

public interface QuestionService {
    Question addQuestion(Question question);

    Question removeQuestion(Long id);

    Collection<Question> qetAllQuestions();

    Optional<Question> findQuestionById(Long id);

    Question getRandomQuestions();
}


