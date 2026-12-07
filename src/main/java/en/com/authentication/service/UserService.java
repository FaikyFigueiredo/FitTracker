package en.com.authentication.service;

import java.util.Optional;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import en.com.authentication.repository.AuthRepository;
import en.com.authentication.user.User;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class UserService implements UserDetailsService{

    final AuthRepository repo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Optional<User> user = repo.findByEmail(username);
        UserDetails toReturn = user.orElseThrow(
            () -> new UsernameNotFoundException("User not found")
        );
        return toReturn;
    }
    
}