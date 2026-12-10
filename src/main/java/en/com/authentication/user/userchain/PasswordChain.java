package en.com.authentication.user.userchain;

import en.com.authentication.exception.AuthException;
import en.com.authentication.exception.AuthExceptionEnum;
import en.com.authentication.user.dto.UserRegisterDTO;

public class PasswordChain implements UserChain {

    @Override
    public void doFilter(UserRegisterDTO usr) {
        if (usr.password() == null)
            throw new AuthException(AuthExceptionEnum.NULL_FIELD);

        if (usr.password().length() < 5)
            throw new AuthException(AuthExceptionEnum.FIELD_TOO_SHORT);
    }
}
