package en.com.authentication.user;

public class UserBuilder {
    public static User build(UserDTO usr){
        return new User(usr.username(), usr.email(), usr.password());
    }
}
