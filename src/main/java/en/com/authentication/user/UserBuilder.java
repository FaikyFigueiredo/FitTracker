package en.com.authentication.user;

public class UserBuilder {
    public static User build(UserRegisterDTO usr) {
        User user = new User();
        user.setEmail(usr.email());
        user.setName(usr.name());
        user.setPassword(usr.password());
        return user;
    }
}
