package en.com.authentication.user.userchain;

import en.com.authentication.user.dto.UserRegisterDTO;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor 
public class EmailChain implements UserChain{

    final UserChain next;

    @Override
    public boolean doFilter(UserRegisterDTO usr) {

        if (usr.email().length() > 50)
            return false;

        if (usr.email().indexOf('@', 0) == -1)
            return false;

        if (usr.email().indexOf('.', 0) == -1)
            return false;

        if (usr.name().indexOf(';', 0) != -1)
            return false;

        return next.doFilter(usr);
    }
}
