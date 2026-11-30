package pedrofaustz.SistemaLogin.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pedrofaustz.SistemaLogin.Config.SecurityConfig;
import pedrofaustz.SistemaLogin.Entity.Usuario;
import pedrofaustz.SistemaLogin.Repository.UserRepository;

import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private UserRepository repository;

    // Teste HTTP
    public String testeUsuario() {
        return "200";
    }

    // Create
    public Usuario createUsuario(Usuario data) {
        if (data == null || repository.existsByEmail(data.getEmail()) == true) {
            throw new IllegalArgumentException("Dados inválidos.");
        }


        data.setSenha(passwordEncoder.encode(data.getSenha()));
        return repository.save(data);
    }

    // Read All
    public List<Usuario> readAllUsuario() {
        return repository.findAll();
    }

    // Read By Id
    public Optional<Usuario> readById(Long id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("ID inválido.");
        }

        return repository.findById(id);
    }

    // Exist By Id
    public Boolean existUsuario(Long id) {
        return repository.existsById(id);
    }

    // Update
    public Usuario updateUsuario(Long id, Usuario data) {
        if (id == null || id <= 0 || data == null) {
            throw new IllegalArgumentException("Dados inválidos.");
        }

        Usuario usuario = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Usuário não encontrado."));

        usuario.setNome(data.getNome());
        usuario.setEmail(data.getEmail());
        usuario.setSenha(passwordEncoder.encode(data.getSenha()));

        return repository.save(usuario);
    }

    // Delete
    public void deleteUsuario(Long id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("ID inválido.");
        }

        if (!repository.existsById(id)) {
            throw new IllegalArgumentException("Usuário não encontrado.");
        }

        repository.deleteById(id);
    }

}