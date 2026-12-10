package en.com.authentication.user.userchain;

import en.com.authentication.exception.AuthException;
import en.com.authentication.exception.AuthExceptionEnum;
import en.com.authentication.user.dto.UserRegisterDTO;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class NameChain implements UserChain{

    final UserChain next;

    @Override
    public void doFilter(UserRegisterDTO usr) {
        if (usr.name() == null)
            throw new AuthException(AuthExceptionEnum.NULL_FIELD);

        if (usr.name().length() < 4)
            throw new AuthException(AuthExceptionEnum.FIELD_TOO_SHORT);

        if (usr.name().length() > 30)
            throw new AuthException(AuthExceptionEnum.FIELD_TOO_LONG);

        if (usr.name().indexOf(';', 0) != -1)
            throw new AuthException(AuthExceptionEnum.POSSIBLE_SQL_INJECTION);

        next.doFilter(usr);
    }
}
