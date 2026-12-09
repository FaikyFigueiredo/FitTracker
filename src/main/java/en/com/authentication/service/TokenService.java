package en.com.authentication.service;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTCreationException;
import com.auth0.jwt.exceptions.JWTVerificationException;

import en.com.authentication.user.User;

@Service
public class TokenService {
    @Value ("${api.security.token.secret}")
    String secretPassword;

    public String createToken(User usr) throws JWTCreationException {
        Algorithm algorithm = Algorithm.HMAC512(secretPassword);
        return JWT.create()
                .withIssuer("FitTracker")
                .withSubject(usr.getEmail())
                .withExpiresAt(getTime())
                .sign(algorithm);
    }
    
    public String validateToken(String token) {
        try{
            Algorithm algorithm = Algorithm.HMAC512(secretPassword);
            return JWT.require(algorithm)
                .withIssuer("FitTracker")
                .build()
                .verify(token)
                .getSubject();
        }catch(JWTVerificationException e){
            return null;
        }

    }
    
    private Instant getTime() {
        return LocalDateTime.now()
                .plusHours(3)
                .toInstant(
                    ZoneOffset.of("-03:00")
                );
    }
}
