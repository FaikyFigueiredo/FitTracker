package en.com.authentication;

import org.springframework.stereotype.Service;

import en.com.authentication.user.UserBuilder;
import en.com.authentication.user.UserLoginDTO;
import en.com.authentication.user.UserRegisterDTO;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class AuthService {

    AuthRepository repo;

    public boolean signup(UserRegisterDTO usr) {
        if (usr.name().equals(""))
            return false;
        if (usr.name().length() < 5)
            return false;
        if (usr.name().indexOf(';', 0) != -1)
            return false;
        if (usr.email().indexOf('@', 0) == -1)
            return false;
        if (usr.email().indexOf('.', 0) == -1)
            return false;
        if (usr.password().length() < 5)
            return false;

        repo.save(UserBuilder.build(usr));

        return true;
    }
    
    public boolean login(UserLoginDTO usr) {
        //TODO: Login Service
        return true;
    }
}
