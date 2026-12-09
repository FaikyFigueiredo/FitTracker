package en.com.authentication.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import en.com.authentication.exception.dto.AuthExceptionDTO;
import lombok.RequiredArgsConstructor;
import tools.jackson.databind.ObjectMapper;

@RestControllerAdvice
@RequiredArgsConstructor 
public class AuthExceptionHandler {

    final ObjectMapper om;

    @ExceptionHandler(AuthException.class)
    public ResponseEntity<AuthExceptionDTO> authExceptionHandler(AuthException exception) {

        AuthExceptionEnum authException = exception.getException();

        AuthExceptionDTO toReturn = new AuthExceptionDTO(
            authException.name(),
            authException.getMessage()
        );

        return ResponseEntity
            .status(authException.getStatus())
            .body(toReturn);
    }
}
