package en.com.authentication.user.userchain;

import en.com.authentication.user.dto.UserRegisterDTO;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor 
public class NameChain implements UserChain{

    final UserChain next;

    @Override
    public boolean doFilter(UserRegisterDTO usr) {

        if (usr.name().length() < 4)
            return false;

        if (usr.name().length() > 30)
            return false;

        if (usr.name().indexOf(';', 0) != -1)
            return false;

        return next.doFilter(usr);
    }

}
