package pedrofaustz.SistemaLogin.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pedrofaustz.SistemaLogin.DTO.UsuarioDTO;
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
    public UsuarioDTO createUsuario(Usuario data) {
        if (data == null || repository.existsByEmail(data.getEmail()) == true) {
            throw new IllegalArgumentException("Dados inválidos.");
        }

        data.setSenha(passwordEncoder.encode(data.getSenha()));
        Usuario UserSave = repository.save(data);

        return toDTO(UserSave);
    }

    // Read All
    public List<UsuarioDTO> readAllUsuario() {
        return repository.findAll()
                .stream()
                .map(this::toDTO)
                .toList();
    }

    // Read By Id
    public Optional<UsuarioDTO> readById(Long id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("ID inválido.");
        }

        return repository.findById(id)
                .map(this::toDTO);
    }

    // Exist By Id
    public Boolean existUsuario(Long id) {
        return repository.existsById(id);
    }

    // DTO
    public UsuarioDTO toDTO(Usuario data){
        UsuarioDTO dto = new UsuarioDTO(
                data.getId(),
                data.getNome(),
                data.getEmail()
        );

        return dto;
    }

    // Update
    public UsuarioDTO updateUsuario(Long id, Usuario data) {
        if (id == null || id <= 0 || data == null) {
            throw new IllegalArgumentException("Dados inválidos.");
        }

        Usuario usuario = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Usuário não encontrado."));

        usuario.setNome(data.getNome());
        usuario.setEmail(data.getEmail());
        usuario.setSenha(passwordEncoder.encode(data.getSenha()));

        Usuario userSave = repository.save(usuario);

        return toDTO(userSave);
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