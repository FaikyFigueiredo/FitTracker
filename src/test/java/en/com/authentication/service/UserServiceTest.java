package en.com.authentication.service;

import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import en.com.authentication.exception.AuthException;
import en.com.authentication.user.dto.UserRegisterDTO;

@SpringBootTest
@ActiveProfiles("test")
public class UserServiceTest {
    
    @Autowired
    UserService us;
    
    @ParameterizedTest
    @CsvSource ({
        "Frieren, frieren@immel.com, elfinha1000",
        "Fern, fern@immel.com, magasibitobaleado",
        "Stark, stark@immel.com, industriasstark",
        "Heiter, heiter@immel.com, clerigodefeituoso",
        "Himmel, himmel@immel.com, heaven",
        "Eisen, eisen@immel.com, anao6000",
        "Flamme, flamme@immel.com, maga7000",
        "Serie, serie@immel.com, elfa8000",
        "Sein, sein@immel.com, outroclerigodefeituoso",
        "Land, land@immel.com, clone2000",
        "Wirbel, wirbel@immel.com, capitao3000",
        "Denken, denken@immel.com, mago4000",
        "Laufen, laufen@immel.com, maga5000",
        "Richter, richter@immel.com, mago6000",
        "Lügner, lugner@immel.com, ilusao7000",
        "Kanne, kanne@immel.com, maga8000",
        "Lawine, lawine@immel.com, gelo9000",
        "Method, method@immel.com, paquitadeserie",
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
    public void shouldReturnTrue (String name, String email, String password) {
        UserRegisterDTO user = new UserRegisterDTO(name, email, password);
        us.signup(user);
    }

    @Test
    public void passwordTooShort () {
        UserRegisterDTO user = new UserRegisterDTO("Übel", "ubel@immel.com", "lebu");
        assertThrows(AuthException.class,
            () -> us.signup(user));
    }

}