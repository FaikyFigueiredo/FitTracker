package en.com.authentication.integration;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.http.HttpHeaders;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import com.fasterxml.jackson.databind.ObjectMapper;

import en.com.authentication.user.dto.UserLoginDTO;
import en.com.authentication.user.dto.UserRegisterDTO;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class LoginTest {

    @Autowired
    MockMvc mock;

    @Autowired
    ObjectMapper mapper;

    @BeforeAll
    public void loginUserForTest() throws Exception {
        
        UserRegisterDTO usr = new UserRegisterDTO(
            "TestMan",
            "test@gmail.com",
            "iamjustatest"
        );
        mock.perform(
            post("/auth/signup")
            .contentType(MediaType.APPLICATION_JSON)
            .content(mapper.writeValueAsString(usr))
        );
    }
    
    @Test
    public void shouldReturnForbidden() throws Exception{
        mock.perform(
            delete("/auth/delete")
        )
        .andExpect(status().isForbidden());
    }
    
    @Test
    public void ShouldReturnOK() throws Exception {
        UserLoginDTO usr = new UserLoginDTO(
            "test@gmail.com",
            "iamjustatest"
        );

        MvcResult response = mock.perform(
            post("/auth/login")
            .contentType(MediaType.APPLICATION_JSON)
            .content(mapper.writeValueAsString(usr))
        )
        .andExpect(status().isOk())
        .andReturn();
        
        String token = response.getResponse().getContentAsString();

        mock.perform(
            delete("/auth/delete")
            .header(
                HttpHeaders.AUTHORIZATION,
                "Bearer " + token
            )
        )
        .andExpect(status().isOk());
    }
}