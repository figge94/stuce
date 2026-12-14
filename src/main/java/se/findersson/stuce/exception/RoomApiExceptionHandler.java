package se.findersson.stuce.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import se.findersson.stuce.controller.api.RoomApiController;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice(assignableTypes = RoomApiController.class)
public class RoomApiExceptionHandler {

    // Hanterar anrop till rum som inte finns
    @ExceptionHandler(RoomNotFoundException.class)
    public ProblemDetail handleRoomNotFound(RoomNotFoundException ex) {

        ProblemDetail problem = ProblemDetail.forStatusAndDetail(
                HttpStatus.NOT_FOUND,
                ex.getMessage()
        );

        problem.setTitle("Rummet hittades inte");

        return problem;
    }

    // Samlar valideringsfel för respektive fält
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ProblemDetail handleValidation(MethodArgumentNotValidException ex) {

        Map<String, String> errors = new HashMap<>();

        ex.getBindingResult().getFieldErrors().forEach(error ->
                errors.put(error.getField(), error.getDefaultMessage())
        );

        ProblemDetail problem = ProblemDetail.forStatusAndDetail(
                HttpStatus.BAD_REQUEST,
                "Ett eller flera fält innehåller ogiltiga värden."
        );

        problem.setTitle("Valideringsfel");
        problem.setProperty("errors", errors);

        return problem;
    }

    // Hanterar felaktig eller oläsbar JSON
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ProblemDetail handleInvalidJson(HttpMessageNotReadableException ex) {

        ProblemDetail problem = ProblemDetail.forStatusAndDetail(
                HttpStatus.BAD_REQUEST,
                "Anropet innehåller felaktig eller oläsbar JSON."
        );

        problem.setTitle("Ogiltigt anrop");

        return problem;
    }
}