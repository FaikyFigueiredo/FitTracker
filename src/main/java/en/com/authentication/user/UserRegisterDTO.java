package en.com.authentication.user;

public record UserRegisterDTO(
    String name,
    String email,
    String password
){}
