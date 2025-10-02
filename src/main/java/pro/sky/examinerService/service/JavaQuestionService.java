package pro.sky.examinerService.service;

import org.springframework.stereotype.Service;
import pro.sky.examinerService.domain.Question;
import pro.sky.examinerService.repository.JavaQuestionRepository;

import java.util.*;

@Service
public class JavaQuestionService implements QuestionService {
    private final Map<Long, Question> questions = new HashMap<>();
    private Long idCounter = 1L;
    private final Random random = new Random();
    private final JavaQuestionRepository javaQuestionRepository;

    public JavaQuestionService(JavaQuestionRepository javaQuestionRepository) {
        this.javaQuestionRepository = javaQuestionRepository;
    }

    @Override
    public Question createQuestion(Question question) {
        if (question.getQuestion() == null || question.getQuestion().isBlank()) {
            throw new IllegalArgumentException("Question text cannot be empty!");
        }
        if (question.getAnswer() == null || question.getAnswer().isBlank()) {
            throw new IllegalArgumentException("Answer cannot be empty!");
        }

        Long id = idCounter++;
        Question newQuestion = new Question(id, question.getQuestion(), question.getAnswer());
        questions.put(id, newQuestion);
        return newQuestion;
    }

    @Override
    public Question removeQuestion(Long id) {
        Question removed = questions.remove(id);
        if (removed == null) {
            throw new NoSuchElementException("Question not found with ID: " + id);
        }
        return removed;
    }

    @Override
    public Collection<Question> qetAllQuestions() {
        return Collections.unmodifiableCollection(questions.values());
    }

    @Override
    public Optional<Question> findQuestionById(Long id) {
        return Optional.ofNullable(questions.get(id));
    }

    @Override
    public Question getRandomQuestions() {
        if (questions.isEmpty()) {
            throw new IllegalStateException("No questions available");
        }
        List<Question> questionList = new ArrayList<>(questions.values());
        return questionList.get(random.nextInt(questionList.size()));
    }
}
