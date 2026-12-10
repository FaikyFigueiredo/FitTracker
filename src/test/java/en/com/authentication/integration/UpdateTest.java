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
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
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
public class UpdateTest {
    @Autowired
    MockMvc mock;
    @Autowired
    ObjectMapper mapper;

    @BeforeAll
    public void setup()throws Exception{
        UserRegisterDTO usr = new UserRegisterDTO(
            "Method",
            "method@immel.com",
            "paquitadeserie"
        );

        mock.perform(
            post("/auth/signup")
            .contentType(MediaType.APPLICATION_JSON)
            .content(mapper.writeValueAsString(usr))
        );
    }

    @Test
    public void shouldReturnOk() throws Exception{
        UserLoginDTO usr = new UserLoginDTO(
            "method@immel.com",
            "paquitadeserie"
        );

        UserRegisterDTO newUsr = new UserRegisterDTO(
            "Method",
            "method@immel.com",
            "paquitadefrieren"
        );

        MvcResult result = mock.perform(
            post("/auth/login")
            .contentType(MediaType.APPLICATION_JSON)
            .content(mapper.writeValueAsString(usr))
        )
        .andExpect(status().isOk())
        .andReturn();

        String token = result.getResponse().getContentAsString();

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

        mock.perform(
            post("/auth/login")
            .contentType(MediaType.APPLICATION_JSON)
            .content(mapper.writeValueAsString(newUsr))
        )
        .andExpect(status().isOk());
    }

    @ParameterizedTest
    @CsvSource({
        "Method, method@immel.com, pqt",
        "Method, , paquitadefrieren"
    })
    public void shouldReturnBadRequest(String name, String email, String password) throws Exception{
        UserLoginDTO usr = new UserLoginDTO(
            "method@immel.com",
            "paquitadefrieren"
        );

        UserRegisterDTO newUsr = new UserRegisterDTO(
            name,
            email,
            password
        );

        MvcResult result = mock.perform(
            post("/auth/login")
            .contentType(MediaType.APPLICATION_JSON)
            .content(mapper.writeValueAsString(usr))
        )
        .andExpect(status().isOk())
        .andReturn();

        String token = result.getResponse().getContentAsString();

        mock.perform(
            put("/auth/update")
            .header(
                HttpHeaders.AUTHORIZATION,
                "Bearer " + token
            )
            .contentType(MediaType.APPLICATION_JSON)
            .content(mapper.writeValueAsString(newUsr))
        )
        .andExpect(status().isBadRequest());
    }
}
