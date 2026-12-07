package en.com.authentication.user;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import en.com.authentication.user.dto.UserRegisterDTO;

public class UserBuilder {
    public static User build(UserRegisterDTO usr) {
        User user = new User();
        user.setEmail(usr.email());
        user.setName(usr.name());
        user.setPassword(encrypt(usr.password()));
        return user;
    }

    private static String encrypt(String toEncrypt) {
        BCryptPasswordEncoder crypt = new BCryptPasswordEncoder();
        return crypt.encode(toEncrypt);
    }
}
