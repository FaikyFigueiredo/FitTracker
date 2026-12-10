package en.com.authentication.service;

import java.util.Optional;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import en.com.authentication.exception.AuthException;
import en.com.authentication.exception.AuthExceptionEnum;
import en.com.authentication.repository.AuthRepository;
import en.com.authentication.user.User;
import en.com.authentication.user.UserBuilder;
import en.com.authentication.user.dto.UserRegisterDTO;
import en.com.authentication.user.userchain.UserChain;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class UserService implements UserDetailsService{

    final AuthRepository repo;
    final UserChain chain;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Optional<User> user = repo.findByEmail(username);
        UserDetails toReturn = user.orElseThrow(
                () -> new UsernameNotFoundException("User not found"));
        return toReturn;
    }
    
    public void signup(UserRegisterDTO usr) {
        
        chain.doFilter(usr);

        if (repo.existsByEmail(usr.email()))
            throw new AuthException(AuthExceptionEnum.EMAIL_ALREADY_EXISTS);
        repo.save(UserBuilder.build(usr));
    }

    public void delete(User usr) {
        repo.delete(usr);
    }

    public void update(UserRegisterDTO newUsr, User usr) {
        
        chain.doFilter(newUsr);

        if (repo.isUsedByAnother(usr.getId(), newUsr.email()))
            throw new AuthException(AuthExceptionEnum.EMAIL_ALREADY_EXISTS);

        User toUpdate = UserBuilder.build(newUsr);

        repo.update(
            usr.getId(),
            toUpdate.getName(),
            toUpdate.getEmail(),
            toUpdate.getPassword()
        );
    }
}