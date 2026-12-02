package pedrofaustz.SistemaLogin.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pedrofaustz.SistemaLogin.Entity.Usuario;

import java.util.Optional;

public interface UserRepository extends JpaRepository<Usuario, Long> {
    boolean existsByEmail(String email);
    Optional<Usuario> findByEmail(String email);
}
