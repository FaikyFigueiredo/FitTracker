package en.com.authentication.exception;

import lombok.Getter;

@Getter
public class AuthException extends RuntimeException{
    
    AuthExceptionEnum exception;

    public AuthException(AuthExceptionEnum ex) {
        super(ex.getMessage());
        exception = ex;
    }

}
