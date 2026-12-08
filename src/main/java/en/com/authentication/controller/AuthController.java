package en.com.authentication.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import en.com.authentication.service.AuthService;
import en.com.authentication.service.UserService;
import en.com.authentication.user.User;
import en.com.authentication.user.dto.UserLoginDTO;
import en.com.authentication.user.dto.UserRegisterDTO;
import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.GetMapping;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    final AuthService srv;
    final UserService usrSrv;
    final AuthenticationManager am;

    @PostMapping("/signup")
    public ResponseEntity<String> signup(@RequestBody @Validated UserRegisterDTO entity) {

        if (!usrSrv.signup(entity))
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();

        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
    
    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody @Validated UserLoginDTO usr) {
        String token = srv.login(usr);
        if (token == null)
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();

        return ResponseEntity.status(HttpStatus.OK).body(token);
    }
    
    @GetMapping("/getUsers")
    public ResponseEntity<List<User>> getUsers() {
        List<User> users = srv.getUsers();
        return ResponseEntity.status(HttpStatus.OK).body(users);
    }
}