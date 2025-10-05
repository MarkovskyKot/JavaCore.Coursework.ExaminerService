package pro.sky.examinerService.repository;

import pro.sky.examinerService.domain.Question;

import java.util.Collection;
import java.util.Optional;

public interface QuestionRepository {
    Question add(Question question);

    Question remove(Long id);

    Optional<Question> findQuestionById(Long id);

    Collection<Question> getAll();
}
