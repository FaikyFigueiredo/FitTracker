package en.com.authentication.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import en.com.authentication.user.User;
import jakarta.transaction.Transactional;

import java.util.List;
import java.util.Optional;


public interface AuthRepository extends CrudRepository<User, UUID>{
    public Optional<User> findByEmail(String email);

    public boolean existsByEmail(String email);


    @Modifying(clearAutomatically = true)
    @Transactional
    @Query("""
        UPDATE User u
        SET u.name = ?2,
            u.email = ?3,
            u.password = ?4
        WHERE u.id = ?1
    """)
    public void update(UUID id, String name, String email, String password);

    @Query("""
        SELECT COUNT(u) > 0
        FROM User u
        WHERE email = ?2
        AND id != ?1
    """)
    public boolean isUsedByAnother(UUID id, String email);

    @Override
    public List<User> findAll();
}