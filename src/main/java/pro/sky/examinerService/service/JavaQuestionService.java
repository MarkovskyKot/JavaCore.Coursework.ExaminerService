package pro.sky.examinerService.service;

import org.springframework.stereotype.Service;
import pro.sky.examinerService.domain.Question;
import pro.sky.examinerService.repository.JavaQuestionRepository;

import java.util.*;

@Service
public class JavaQuestionService implements QuestionService {
    private final JavaQuestionRepository javaQuestionRepository;
    private final Random random = new Random();

    public JavaQuestionService(JavaQuestionRepository javaQuestionRepository) {
        this.javaQuestionRepository = javaQuestionRepository;
    }

    @Override
    public Question addQuestion(Question question) {
        return javaQuestionRepository.add(question);
    }

    @Override
    public Question removeQuestion(Long id) {
        Question removed = javaQuestionRepository.remove(id);
        if (removed == null) {
            throw new NoSuchElementException("Question not found with ID: " + id);
        }
        return removed;
    }

    @Override
    public Collection<Question> qetAllQuestions() {
        return javaQuestionRepository.getAll();
    }

    @Override
    public Optional<Question> findQuestionById(Long id) {
        return javaQuestionRepository.findQuestionById(id);
    }

    @Override
    public Question getRandomQuestions() {
        Collection<Question> allQuestions = javaQuestionRepository.getAll();
        if (allQuestions.isEmpty()) {
            throw new IllegalStateException("No questions available");
        }
        int randomIndex= random.nextInt(allQuestions.size());
        return allQuestions.stream()
                .skip(randomIndex)
                .findFirst()
                .orElseThrow(()->new IllegalStateException("Failed to get random question"));
    }
}
