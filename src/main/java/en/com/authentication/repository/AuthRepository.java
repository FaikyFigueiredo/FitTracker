package en.com.authentication.repository;

import java.util.UUID;

import org.springframework.data.repository.CrudRepository;

import en.com.authentication.user.User;

import java.util.List;
import java.util.Optional;


public interface AuthRepository extends CrudRepository<User, UUID>{
    public Optional<User> findByEmail(String email);

    public boolean existsByEmail(String email);

    @Override
    public List<User> findAll();
}