package pro.sky.examinerService.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class ExamException extends RuntimeException {
    public ExamException(String message) {
        super(message);
    }
}
