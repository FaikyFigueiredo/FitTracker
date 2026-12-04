package en.com.authentication;

import org.springframework.stereotype.Service;

import en.com.authentication.user.UserDTO;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class AuthService {

    AuthRepository repo;

    public boolean signup(UserDTO usr) {
        if (usr.username().equals(""))
            return false;
        if (usr.username().length() < 5)
            return false;
        if (usr.username().indexOf(';', 0) != -1)
            return false;
        if (usr.email().indexOf('@', 0) == -1)
            return false;
        if (usr.email().indexOf('.', 0) == -1)
            return false;
        if (usr.password().length() < 5)
            return false;
        repo.signup(usr);

        return true;
    }
}
