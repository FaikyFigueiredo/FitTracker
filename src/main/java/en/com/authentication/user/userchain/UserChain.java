package en.com.authentication.user.userchain;

import en.com.authentication.user.dto.UserRegisterDTO;

public interface UserChain {
    public void doFilter(UserRegisterDTO usr);
}
