package en.com.authentication;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import en.com.authentication.user.UserLoginDTO;
import en.com.authentication.user.UserRegisterDTO;
import lombok.AllArgsConstructor;


@RestController
@RequestMapping("/auth")
@AllArgsConstructor
public class AuthController {

    AuthService srv;

    @PostMapping("/signup")
    public ResponseEntity<String> postMethodName(@RequestBody @Validated UserRegisterDTO entity) {

        if (!srv.signup(entity))
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();

        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
    
    @PostMapping("/login")
    public ResponseEntity<String> postMethodName(@RequestBody @Validated UserLoginDTO usr) {
        //TODO: process POST request
        
        return ResponseEntity.status(HttpStatus.OK).build();
    }
    
}
