package en.com.authentication.integration;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import com.fasterxml.jackson.databind.ObjectMapper;

import en.com.authentication.user.dto.UserRegisterDTO;

@SpringBootTest
@ActiveProfiles ("test")
@AutoConfigureMockMvc
@TestInstance (TestInstance.Lifecycle.PER_CLASS)

public class DeleteTest {
    @Autowired
    MockMvc mock; 
    @Autowired 
    ObjectMapper map;

    @BeforeAll
    void setup () throws Exception {
        UserRegisterDTO user = new UserRegisterDTO("Himmel", "himmel@immel.com", "heaven");

        mock.perform(post("/auth/signup")
        .contentType(MediaType.APPLICATION_JSON)
        .content(map.writeValueAsString(user)));
    }

    @Test
    void SucessfullyDelete () throws Exception {
        UserRegisterDTO user = new UserRegisterDTO("Himmel", "himmel@immel.com", "heaven");

        MvcResult umnomelegal = mock.perform(post("/auth/login")
        .contentType(MediaType.APPLICATION_JSON)
        .content(map.writeValueAsString(user))
        ).andReturn();

        String tolkien = umnomelegal.getResponse().getContentAsString();
        
        mock.perform(
            delete("/auth/delete")
            .header(HttpHeaders.AUTHORIZATION, "Bearer "+tolkien)
        ).andExpect(status().isOk());

    }

    @Test
    void FailedDelete () throws Exception {
        mock.perform(
            delete("/auth/delete")
        ).andExpect(status().isForbidden());

    }
}