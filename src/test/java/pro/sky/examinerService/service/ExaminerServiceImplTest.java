package pro.sky.examinerService.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import pro.sky.examinerService.domain.Question;
import pro.sky.examinerService.exception.ExamException;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ExaminerServiceImplTest {

    @Mock
    private QuestionService questionService;

    @InjectMocks
    private ExaminerServiceImpl examinerService;

    Question question1 = new Question(2L, "What is a class?", "A template for creating objects");
    Question question2 = new Question(3L, "What is a method?", "A function inside a class");
    Question question3 = new Question(4L, "What are variables??", "Containers for storing data values");
    Question question4 = new Question(5L, "Name the types of variables", "primitive and reference");

    // Тест на успешное получение вопросов
    @Test
    void getQuestions_WhenValidAmount_ShouldReturnUniqueQuestions() {
        // Arrange
        int requestedAmount = 3;
        Collection<Question> allQuestions = Arrays.asList(question1, question2, question3, question4);

        when(questionService.qetAllQuestions()).thenReturn(allQuestions);
        when(questionService.getRandomQuestions())
                .thenReturn(question1)
                .thenReturn(question2)
                .thenReturn(question3);

        // Act
        Collection<Question> result = examinerService.getQuestions(requestedAmount);

        // Assert
        assertNotNull(result);
        assertEquals(requestedAmount, result.size());
        assertTrue(result.contains(question1));
        assertTrue(result.contains(question2));
        assertTrue(result.contains(question3));

        verify(questionService, times(1)).qetAllQuestions();
        verify(questionService, times(3)).getRandomQuestions();
    }

    // Тест на исключение при запросе большего количества вопросов, чем доступно
    @Test
    void getQuestions_WhenAmountExceedsAvailable_ShouldThrowExamException() {
        // Arrange
        int requestedAmount = 5;
        Collection<Question> allQuestions = Arrays.asList(question1, question2, question3);

        when(questionService.qetAllQuestions()).thenReturn(allQuestions);

        // Act & Assert
        ExamException exception = assertThrows(ExamException.class,
                () -> examinerService.getQuestions(requestedAmount));

        assertEquals("Requested amount (5) exceeds available questions (3)", exception.getMessage());
        verify(questionService, times(1)).qetAllQuestions();
        verify(questionService, never()).getRandomQuestions();
    }

    // Тест на обработку дубликатов при генерации случайных вопросов
    @Test
    void getQuestions_WhenRandomReturnsDuplicates_ShouldContinueUntilUniqueAmountReached() {
        // Arrange
        int requestedAmount = 2;
        Collection<Question> allQuestions = Arrays.asList(question1, question2, question3);

        when(questionService.qetAllQuestions()).thenReturn(allQuestions);
        when(questionService.getRandomQuestions())
                .thenReturn(question1)  // первый вызов - question1
                .thenReturn(question1)  // второй вызов - дубликат, должен быть пропущен
                .thenReturn(question2); // третий вызов - question2

        // Act
        Collection<Question> result = examinerService.getQuestions(requestedAmount);

        // Assert
        assertEquals(requestedAmount, result.size());
        assertTrue(result.contains(question1));
        assertTrue(result.contains(question2));

        verify(questionService, times(3)).getRandomQuestions(); // 3 вызова из-за дубликата
    }

    // Тест на запрос нулевого количества вопросов
    @Test
    void getQuestions_WhenAmountIsZero_ShouldReturnEmptyCollection() {
        // Arrange
        int requestedAmount = 0;
        Collection<Question> allQuestions = Arrays.asList(question1, question2, question3);

        when(questionService.qetAllQuestions()).thenReturn(allQuestions);

        // Act
        Collection<Question> result = examinerService.getQuestions(requestedAmount);

        // Assert
        assertNotNull(result);
        assertTrue(result.isEmpty());
        verify(questionService, times(1)).qetAllQuestions();
        verify(questionService, never()).getRandomQuestions();
    }

    // Тест на запрос максимально возможного количества вопросов
    @Test
    void getQuestions_WhenAmountEqualsAvailable_ShouldReturnAllQuestions() {
        // Arrange
        Collection<Question> allQuestions = Arrays.asList(question1, question2, question3);
        int requestedAmount = allQuestions.size();

        when(questionService.qetAllQuestions()).thenReturn(allQuestions);
        // Эмулируем случайные возвраты всех вопросов (возможно с дубликатами)
        when(questionService.getRandomQuestions())
                .thenReturn(question1)
                .thenReturn(question1) // дубликат
                .thenReturn(question2)
                .thenReturn(question3)
                .thenReturn(question2); // дубликат

        // Act
        Collection<Question> result = examinerService.getQuestions(requestedAmount);

        // Assert
        assertEquals(requestedAmount, result.size());
        assertEquals(new HashSet<>(allQuestions), new HashSet<>(result));
    }

    // Тест на пустую базу вопросов
    @Test
    void getQuestions_WhenNoQuestionsAvailable_ShouldThrowException() {
        // Arrange
        int requestedAmount = 1;
        Collection<Question> allQuestions = Collections.emptyList();

        when(questionService.qetAllQuestions()).thenReturn(allQuestions);

        // Act & Assert
        ExamException exception = assertThrows(ExamException.class,
                () -> examinerService.getQuestions(requestedAmount));

        assertEquals("Requested amount (1) exceeds available questions (0)", exception.getMessage());
    }

    // Тест на проверку уникальности возвращаемых вопросов
    @Test
    void getQuestions_ShouldReturnUniqueQuestions() {
        // Arrange
        int requestedAmount = 3;
        Collection<Question> allQuestions = Arrays.asList(question1, question2, question3, question4);

        when(questionService.qetAllQuestions()).thenReturn(allQuestions);
        when(questionService.getRandomQuestions())
                .thenReturn(question1)
                .thenReturn(question2)
                .thenReturn(question3);

        // Act
        Collection<Question> result = examinerService.getQuestions(requestedAmount);

        // Assert - проверяем что все вопросы уникальны
        assertEquals(requestedAmount, new HashSet<>(result).size());
        assertEquals(requestedAmount, result.size());
    }

    // Тест на граничное значение (amount = 1)
    @Test
    void getQuestions_WhenSingleQuestionRequested_ShouldReturnSingleQuestion() {
        // Arrange
        int requestedAmount = 1;
        Collection<Question> allQuestions = Arrays.asList(question1, question2, question3);

        when(questionService.qetAllQuestions()).thenReturn(allQuestions);
        when(questionService.getRandomQuestions()).thenReturn(question1);

        // Act
        Collection<Question> result = examinerService.getQuestions(requestedAmount);

        // Assert
        assertEquals(1, result.size());
        assertTrue(result.contains(question1));
    }
}