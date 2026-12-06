package en.com.authentication.user;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class UserBuilder {
    public static User build(UserRegisterDTO usr) {
        BCryptPasswordEncoder crypt = new BCryptPasswordEncoder();
        User user = new User();
        user.setEmail(usr.email());
        user.setName(usr.name());
        user.setPassword(crypt.encode(usr.password()));
        return user;
    }
}
