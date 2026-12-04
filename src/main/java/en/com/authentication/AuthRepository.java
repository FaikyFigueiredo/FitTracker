package en.com.authentication;

import org.springframework.stereotype.Repository;

import en.com.authentication.user.UserDTO;

@Repository
public class AuthRepository {
    public boolean signup(UserDTO usr) {
        return true;
    }
}
