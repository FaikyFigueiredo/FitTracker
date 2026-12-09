package en.com.authentication.integration;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import com.fasterxml.jackson.databind.ObjectMapper;

import en.com.authentication.repository.AuthRepository;
import en.com.authentication.user.dto.UserRegisterDTO;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest //Indica que essa é uma classe de teste do springboot
@AutoConfigureMockMvc //Configura o mock mvc automaticamente
@ActiveProfiles("test") //Ativa o perfil de testes para não gravar no banco de dados verdadeiro
public class RegisterTest {

    @Autowired 
    MockMvc mock; //MockMvc serve para simular requisições HTTP, mais informações no teste

    @Autowired
    ObjectMapper mapper; //Classe de mapeamento de classes, é como um tradutor de classe java para objeto javascript

    @Autowired
    AuthRepository repo; //Classe que cria consultas/inserções/deleções no banco de dados

    @ParameterizedTest
    @CsvSource({
        "Frieren, frieren@immel.com, elfa1000",
        "Fern, fern@immel.com, maga2000",
        "Stark, stark@immel.com, guerreiro3000",
        "Heiter, heiter@immel.com, sacerdote4000",
        "Himmel, himmel@immel.com, heroi5000",
        "Eisen, eisen@immel.com, anao6000",
        "Flamme, flamme@immel.com, maga7000",
        "Serie, serie@immel.com, elfa8000",
        "Sein, sein@immel.com, sacerdote9000",
        "Übel, ubel@immel.com, magia1000",
        "Land, land@immel.com, clone2000",
        "Wirbel, wirbel@immel.com, capitao3000",
        "Denken, denken@immel.com, mago4000",
        "Laufen, laufen@immel.com, maga5000",
        "Richter, richter@immel.com, mago6000",
        "Lügner, lugner@immel.com, ilusao7000",
        "Kanne, kanne@immel.com, maga8000",
        "Lawine, lawine@immel.com, gelo9000",
        "Method, method@immel.com, maga10000",
        "Genau, genau@immel.com, mestre11000",
        "Sense, sense@immel.com, maga12000",
        "Aura, aura@immel.com, demonio13000",
        "Qual, qual@immel.com, demonio14000",
        "Macht, macht@immel.com, demonio15000",
        "Solitar, solitar@immel.com, demonio16000",
        "Revolte, revolte@immel.com, demonio17000",
        "Dragon, dragon@immel.com, guerreiro18000",
        "Graf Granat, granat@immel.com, nobre19000",
        "Falsch, falsch@immel.com, clone20000",
        "Fressen, fressen@immel.com, demonio21000"
    })
    public void registerUser(String name, String email, String password) throws Exception {
        UserRegisterDTO usr = new UserRegisterDTO( //Cria dados que seriam enviados pelo FrontEnd
            name,
            email,
            password
        );
        mock.perform(post("/auth/signup") //Mock Perform -> Realiza uma requisição simulada, no caso, de post
                .contentType(MediaType.APPLICATION_JSON) //Declara o tipo de conteúdo enviado, no caso, um JSON, padrão para aplicações web
                .content(mapper.writeValueAsString(usr)) //Aqui o mapper mapeia a nossa classe para o formato de JSON
        ) //Fecha a requisição, realizando-a de fato
        .andExpect(status().isCreated()); //Espera o código 201 ser retornado pelo servidor, se não, teste dá erro

        repo.findByEmail(usr.email()).orElseThrow(
            () -> new Exception("ERROR, User should be created in the DB")
        ); //Joga Excessão pra dizer que o Usuário não foi encontrado no BD
    }

    @ParameterizedTest
    @CsvSource({
        "IAmTheNightIAmTheVengenceIAmBatman, batman@gmail.com, batpsswd123",
        "Robin, robinthebatmansbestsidekickereverthatbeatallthevillains@batcave.batfriend.bat, robin123",
        "Me, me@gmail.com, iamacoolguy",
        "ShortPassword, short@gmail.com, hbo",
        "IDontHaveEmail, nothing, IDontHave",
        "Mr.Hacker, ;DELETE FROM USERS;, imaprofessionalhacker"
    })
    public void shouldReturnBadRequest(String name, String email, String password) throws Exception {
        UserRegisterDTO usr = new UserRegisterDTO( //Cria dados que seriam enviados pelo FrontEnd
            name,
            email,
            password
        );
        mock.perform(post("/auth/signup") //Mock Perform -> Realiza uma requisição simulada, no caso, de post
                .contentType(MediaType.APPLICATION_JSON) //Declara o tipo de conteúdo enviado, no caso, um JSON, padrão para aplicações web
                .content(mapper.writeValueAsString(usr)) //Aqui o mapper mapeia a nossa classe para o formato de JSON
        ) //Fecha a requisição, realizando-a de fato
                .andExpect(status().isBadRequest()); //Espera o código 201 ser retornado pelo servidor, se não, teste dá erro
    }
    
    @Test
    public void shouldReturnConflict() throws Exception {

        UserRegisterDTO usr = new UserRegisterDTO( // Cria dados que seriam enviados pelo FrontEnd
            "TwinBrothers",
            "twinbrothers@gmail.com",
            "twinpassword"
        );

        mock.perform(post("/auth/signup") //Mock Perform -> Realiza uma requisição simulada, no caso, de post
            .contentType(MediaType.APPLICATION_JSON) //Declara o tipo de conteúdo enviado, no caso, um JSON, padrão para aplicações web
            .content(mapper.writeValueAsString(usr)) //Aqui o mapper mapeia a nossa classe para o formato de JSON
        ) //Fecha a requisição, realizando-a de fato
        .andExpect(status().isCreated());

        mock.perform(post("/auth/signup") // Mock Perform -> Realiza uma requisição simulada, no caso, de post
            .contentType(MediaType.APPLICATION_JSON) // Declara o tipo de conteúdo enviado, no caso, um JSON, padrão para aplicações web
            .content(mapper.writeValueAsString(usr)) // Aqui o mapper mapeia a nossa classe para o formato de JSON
        ) // Fecha a requisição, realizando-a de fato
        .andExpect(status().isConflict());
    }
}
