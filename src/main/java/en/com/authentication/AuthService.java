package en.com.authentication;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import en.com.authentication.user.User;
import en.com.authentication.user.UserBuilder;
import en.com.authentication.user.dto.UserLoginDTO;
import en.com.authentication.user.dto.UserRegisterDTO;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class AuthService {

    AuthRepository repo;
    AuthenticationManager am;
    TokenService ts;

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
    
    public String login(UserLoginDTO usr) {
        String toReturn;
        try{
            Authentication auth = am.authenticate(
                new UsernamePasswordAuthenticationToken(
                    usr.email(), usr.password()
                )
            );
            toReturn = ts.createToken((User)auth.getPrincipal());
        } catch (Exception e) {
            toReturn = null;
        }

        return toReturn;
    }
}
