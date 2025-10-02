package pro.sky.examinerService.repository;

import org.springframework.stereotype.Repository;
import pro.sky.examinerService.domain.Question;

import java.util.*;

@Repository
public class JavaQuestionRepository implements QuestionRepository {
    private final Map<Long, Question> questions = new HashMap<>();
    private static final Long idCounter = 1L;

    private void questions() {
        List<Question> baseQuestions = Arrays.asList(
                new Question(generateId(), "What is JAVA?", "Programming language"),
                new Question(generateId(), "What is a class?", "A template for creating objects"),
                new Question(generateId(), "What is a method?", "A function inside a class"),
                new Question(generateId(), "What are variables??", "Containers for storing data values"),
                new Question(generateId(), "Name the types of variables", "primitive and reference")
        );
        baseQuestions.forEach(q -> questions.put(q.getId(), q));
    }

    private Long generateId() {
        return idCounter+1L;
    }

    @Override
    public Question create(Question question) {
        question.setId(generateId());
        questions.put(question.getId(),question);
        return question;
    }

    @Override
    public Question add(Long id) {
        return null;
    }

    @Override
    public Question remove(Long id) {
        return null;
    }

    @Override
    public Optional<Question> findQuestionById(Long id) {
        return Optional.empty();
    }

    @Override
    public Collection<Question> getAll() {
        return List.of();
    }
}
