package backend.authservice.modules.users.domain.repositories;


import backend.authservice.modules.users.domain.entities.User;
import org.hibernate.query.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.awt.print.Pageable;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, String> {

    @Query("SELECT u FROM users u WHERE u.email = :email")
    Optional<User> getByEmail(String email);

    Page findAll(Pageable pageable);
}
