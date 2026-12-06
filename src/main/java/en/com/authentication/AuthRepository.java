package en.com.authentication;

import java.util.UUID;

import org.springframework.data.repository.CrudRepository;

import en.com.authentication.user.User;

public interface AuthRepository extends CrudRepository<User, UUID>{

}