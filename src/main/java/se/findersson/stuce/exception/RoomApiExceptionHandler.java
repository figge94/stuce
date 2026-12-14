package se.findersson.stuce.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import se.findersson.stuce.controller.api.RoomApiController;

@RestControllerAdvice(assignableTypes = RoomApiController.class)
public class RoomApiExceptionHandler {

    // Handle requests for rooms that do not exist
    @ExceptionHandler(RoomNotFoundException.class)
    public ProblemDetail handleRoomNotFound(RoomNotFoundException ex) {

        return ProblemDetail.forStatusAndDetail(
                HttpStatus.NOT_FOUND,
                ex.getMessage()
        );
    }
}