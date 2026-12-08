package en.com.authentication;

import org.junit.jupiter.api.Test;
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

    @Test
    public void registerUser() throws Exception {
        UserRegisterDTO usr = new UserRegisterDTO( //Cria dados que seriam enviados pelo FrontEnd
            "Cleiton",
            "cleitin@gmail.com",
            "cleiton,o-grande"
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
    
}
