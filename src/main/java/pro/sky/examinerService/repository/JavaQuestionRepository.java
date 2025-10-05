package pro.sky.examinerService.repository;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Repository;
import pro.sky.examinerService.domain.Question;

import java.util.*;

@Repository
public class JavaQuestionRepository implements QuestionRepository {
    private final Map<Long, Question> questions = new HashMap<>();
    private static Long idCounter = 1L;

    @PostConstruct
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
        return idCounter++;
    }

    @Override
    public Question add(Question question) {
        question.setId(generateId());
        questions.put(question.getId(), question);
        return question;
    }

    @Override
    public Question remove(Long id) {
        Question removed = questions.remove(id);
        if (removed == null) {
            throw new NoSuchElementException("Question not found with ID: " + id);
        }
        return removed;
    }

    @Override
    public Optional<Question> findQuestionById(Long id) {
        return Optional.ofNullable(questions.get(id));
    }

    @Override
    public Collection<Question> getAll() {
        return Collections.unmodifiableCollection(questions.values());
    }
}
