package en.com.authentication.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import en.com.authentication.user.User;

import java.util.List;
import java.util.Optional;


public interface AuthRepository extends CrudRepository<User, UUID>{
    public Optional<User> findByEmail(String email);

    public boolean existsByEmail(String email);

    @Query("""
        UPDATE USERS u
        SET u.name = ?2,
            u.email = ?3,
            u.password = ?4
        WHERE u.id = ?1;
    """)
    public void update(UUID id, String name, String email, String password);

    @Override
    public List<User> findAll();
}