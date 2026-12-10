package en.com.authentication.integration;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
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

        UserRegisterDTO user = new UserRegisterDTO(
            "Stark",
            "stark@immel.com",
            "industriasstark"
        );

        mock.perform(
            post("/auth/signup")
            .contentType(MediaType.APPLICATION_JSON)
            .content(mapper.writeValueAsString(usr))
        );

        mock.perform(
            post("/auth/signup")
            .contentType(MediaType.APPLICATION_JSON)
            .content(mapper.writeValueAsString(user))
        );
    }
    
    @ParameterizedTest
    @CsvSource({
        "stark@immel.com, industriasstark",
        "test@gmail.com, iamjustatest"
    })
    public void shouldReturnOK(String email, String password) throws Exception {
        UserLoginDTO usr = new UserLoginDTO(
            email,
            password
        );

        UserRegisterDTO newUsr = new UserRegisterDTO(
            "IWasUpdated",
            email,
            password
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
            put("/auth/update")
            .header(
                HttpHeaders.AUTHORIZATION,
                "Bearer " + token
            )
            .contentType(MediaType.APPLICATION_JSON)
            .content(mapper.writeValueAsString(newUsr))
        )
        .andExpect(status().isOk());
    }

    @Test
    public void shouldReturnBadRequest() throws Exception{
        UserLoginDTO user = new UserLoginDTO("stark@immel.com", "tonystark");

        mock.perform(post("/auth/login")
        .contentType(MediaType.APPLICATION_JSON)
        .content(mapper.writeValueAsString(user)))
        .andExpect(status().isBadRequest());
    }

    @Test
    public void shouldReturnNotFound() throws Exception{
        UserLoginDTO user = new UserLoginDTO("morceguinho@immel.com", "imbatman");

        mock.perform(post("/auth/login")
        .contentType(MediaType.APPLICATION_JSON)
        .content(mapper.writeValueAsString(user)))
        .andExpect(status().isNotFound());
    }
}