package en.com.authentication.service;

import java.util.List;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import en.com.authentication.exception.AuthException;
import en.com.authentication.exception.AuthExceptionEnum;
import en.com.authentication.repository.AuthRepository;
import en.com.authentication.user.User;
import en.com.authentication.user.dto.UserLoginDTO;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor 
public class AuthService{

    final AuthRepository repo;
    final AuthenticationManager am;
    final TokenService ts;
    
    public String login(UserLoginDTO usr) {
        String toReturn;

        if(usr.email().indexOf(';', 0) != -1)
            throw new AuthException(AuthExceptionEnum.POSSIBLE_SQL_INJECTION);
        else if (repo.existsByEmail(usr.email()))
            throw new AuthException(AuthExceptionEnum.EMAIL_NOT_FOUND);

        try {
            Authentication auth = am.authenticate(
                new UsernamePasswordAuthenticationToken(
                    usr.email(),
                    usr.password()
                )
            );
            toReturn = ts.createToken((User) auth.getPrincipal());
        } catch (Exception e) {
            throw new AuthException(AuthExceptionEnum.PASSWORD_INCORRECT);
        }

        return toReturn;
    }
    
    public List<User> getUsers(){
        return repo.findAll();
    }
}
