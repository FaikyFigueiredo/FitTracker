package en.com.authentication;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import com.fasterxml.jackson.databind.ObjectMapper;

import en.com.authentication.user.dto.UserRegisterDTO;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
public class RegisterTest {

    @Autowired 
    MockMvc mock;

    @Autowired
    ObjectMapper mapper;

    @Test
    public void registerUser() throws Exception {
        UserRegisterDTO usr = new UserRegisterDTO(
            "Cleiton",
            "cleitin@gmail.com",
            "cleiton,o-grande"
        );
        mock.perform(post("/auth/signup")
            .contentType(MediaType.APPLICATION_JSON)
            .content(mapper.writeValueAsString(usr))
        )
        .andExpect(status().isCreated());
    }
    
}
