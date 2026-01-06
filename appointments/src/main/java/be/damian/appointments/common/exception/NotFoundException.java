package be.damian.appointments.common.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND) // si non gérée ailleurs -> réponse HTTP 404
public class NotFoundException extends RuntimeException {

    public NotFoundException(String message) {
        super(message); // message affiché dans ton handler
    }
}
