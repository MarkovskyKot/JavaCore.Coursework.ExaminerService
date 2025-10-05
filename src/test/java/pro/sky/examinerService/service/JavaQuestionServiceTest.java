package pro.sky.examinerService.service;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import pro.sky.examinerService.domain.Question;
import pro.sky.examinerService.repository.JavaQuestionRepository;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class JavaQuestionServiceTest {

    @Mock
    JavaQuestionRepository javaQuestionRepository;

    @InjectMocks
    JavaQuestionService javaQuestionService;

    Question question0 = new Question(null, "What is JAVA?", "Programming language");
    Question question1 = new Question(2L, "What is a class?", "A template for creating objects");
    Question question2 = new Question(3L, "What is a method?", "A function inside a class");
    Question question3 = new Question(4L, "What are variables??", "Containers for storing data values");
    Question question4 = new Question(5L, "Name the types of variables", "primitive and reference");

    // Тесты для addQuestion
    @Test
    void ifUseAddQuestion_ShouldReturnAddedQuestion() {
        when(javaQuestionRepository.add(question0)).thenReturn(question0);

        Question result = javaQuestionService.addQuestion(question0);

        Assertions.assertThat(result).isEqualTo(question0);
    }

    // Тесты для removeQuestion
    @Test
    void ifUseRemoveQuestion_WhenQuestionExists_ShouldReturnRemovedQuestion() {
        when(javaQuestionRepository.remove(2L)).thenReturn(question1);

        Question result = javaQuestionService.removeQuestion(2L);

        assertEquals(question1, result);
    }

    @Test
    void removeQuestion_WhenQuestionNotExists_ShouldThrowException() {
        when(javaQuestionRepository.remove(99L)).thenReturn(null);

        assertThrows(NoSuchElementException.class, () -> javaQuestionService.removeQuestion(99L));
    }

    // Тесты для getAllQuestions
    @Test
    void getAllQuestions_ShouldReturnAllQuestions() {
        List<Question> expected = Arrays.asList(question1, question2, question3, question4);
        when(javaQuestionRepository.getAll()).thenReturn(expected);

        Collection<Question> result = javaQuestionService.qetAllQuestions();

        assertEquals(expected, result);
    }

    @Test
    void getAllQuestions_WhenEmpty_ShouldReturnEmptyCollection() {
        when(javaQuestionRepository.getAll()).thenReturn(Collections.emptyList());

        Collection<Question> result = javaQuestionService.qetAllQuestions();

        assertTrue(result.isEmpty());
    }

    // Тесты для findQuestionById
    @Test
    void findQuestionById_WhenQuestionExists_ShouldReturnQuestion() {
        when(javaQuestionRepository.findQuestionById(3L)).thenReturn(Optional.of(question2));

        Optional<Question> result = javaQuestionService.findQuestionById(3L);

        assertTrue(result.isPresent());
        assertEquals(question2, result.get());
    }

    @Test
    void findQuestionById_WhenQuestionNotExists_ShouldReturnEmpty() {
        when(javaQuestionRepository.findQuestionById(99L)).thenReturn(Optional.empty());

        Optional<Question> result = javaQuestionService.findQuestionById(99L);

        assertTrue(result.isEmpty());
    }

    // Тесты для getRandomQuestion
    @Test
    void getRandomQuestion_WhenQuestionsExist_ShouldReturnRandomQuestion() {
        List<Question> questions = Arrays.asList(question1, question2, question3);
        when(javaQuestionRepository.getAll()).thenReturn(questions);

        Question result = javaQuestionService.getRandomQuestions();

        assertTrue(questions.contains(result));
    }

    @Test
    void getRandomQuestion_WhenEmptyRepository_ShouldThrowException() {
        when(javaQuestionRepository.getAll()).thenReturn(Collections.emptyList());

        assertThrows(IllegalStateException.class, () -> javaQuestionService.getRandomQuestions());
    }

    @Test
    void getRandomQuestion_WithSingleQuestion_ShouldReturnSameQuestion() {
        when(javaQuestionRepository.getAll()).thenReturn(Collections.singletonList(question1));

        Question result = javaQuestionService.getRandomQuestions();

        assertEquals(question1, result);
    }
}