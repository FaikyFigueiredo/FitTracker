package en.com.authentication.exception.dto;

public record AuthExceptionDTO(
    String error,
    String message
) {}
