package be.damian.appointments.common.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.CONFLICT) // 409 par défaut si l'exception remonte
public class ConflictException extends RuntimeException {

    public ConflictException(String message) {
        super(message);
    }
}
