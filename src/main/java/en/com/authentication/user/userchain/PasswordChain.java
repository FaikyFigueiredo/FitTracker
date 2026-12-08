package en.com.authentication.user.userchain;

import en.com.authentication.user.dto.UserRegisterDTO;

public class PasswordChain implements UserChain {

    @Override
    public boolean doFilter(UserRegisterDTO usr) {
        
        if (usr.password().length() < 5)
            return false;

        return true;
    }
}
