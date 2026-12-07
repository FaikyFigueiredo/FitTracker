package en.com.authentication.user.dto;

public record UserRegisterDTO(
    String name,
    String email,
    String password
){}
