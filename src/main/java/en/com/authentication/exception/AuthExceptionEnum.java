package en.com.authentication.exception;

import org.springframework.http.HttpStatus;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor 
public enum AuthExceptionEnum {

    NULL_FIELD(
        HttpStatus.BAD_REQUEST,
        "Some field is null"
    ),

    FIELD_TOO_SHORT(
        HttpStatus.BAD_REQUEST,
        "Some field has few letters"
    ),
            
    FIELD_TOO_LONG(
        HttpStatus.BAD_REQUEST,
        "Some field has too much letters"
    ),
            
    POSSIBLE_SQL_INJECTION(
        HttpStatus.BAD_REQUEST,
            "There's a ; in some field, it could break the DB"
    ),

    INVALID_EMAIL(
        HttpStatus.BAD_REQUEST,
        "Missing @ or . in the email field"
    ),

    EMAIL_ALREADY_EXISTS(
        HttpStatus.CONFLICT,
        "Email already in use"
    ),
            
    PASSWORD_INCORRECT(
        HttpStatus.BAD_REQUEST,
        "Password inserted is incorrect"
    ),
    
    EMAIL_NOT_FOUND(
        HttpStatus.NOT_FOUND,
        "There's no user with this email"
    );
    
    final HttpStatus status;
    final String message;
}
