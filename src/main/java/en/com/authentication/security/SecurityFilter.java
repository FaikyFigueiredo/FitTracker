package en.com.authentication.security;

import java.io.IOException;
import java.util.NoSuchElementException;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import en.com.authentication.repository.AuthRepository;
import en.com.authentication.service.TokenService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Component
public class SecurityFilter extends OncePerRequestFilter{

    final TokenService ts;
    final AuthRepository repo;

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain
    ) throws ServletException, IOException, NoSuchElementException {
        String token = getToken(request);
        if (token == null) {
            filterChain.doFilter(request, response);
            return;
        } else {
            String email = ts.validateToken(token);
            if (email == null) {
                filterChain.doFilter(request, response);
                return;
            }
            UserDetails usr = repo.findByEmail(email).orElseThrow();
            Authentication auth = new UsernamePasswordAuthenticationToken(usr, null, usr.getAuthorities());
            SecurityContextHolder.getContext().setAuthentication(auth);
            filterChain.doFilter(request, response);
        }
    }
    
    private String getToken(HttpServletRequest request) {
        String authHeader = request.getHeader("Authorization");
        if(authHeader == null || !authHeader.startsWith("Bearer "))
            return null;
        return authHeader.substring(7).trim();
    }
}
