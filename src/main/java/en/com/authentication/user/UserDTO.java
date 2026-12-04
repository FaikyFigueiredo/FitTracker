package en.com.authentication.user;

public record UserDTO(
    String username,
    String email,
    String password
){}
