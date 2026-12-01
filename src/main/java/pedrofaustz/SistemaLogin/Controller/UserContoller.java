package pedrofaustz.SistemaLogin.Controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import pedrofaustz.SistemaLogin.DTO.UsuarioDTO;
import pedrofaustz.SistemaLogin.Entity.Usuario;
import pedrofaustz.SistemaLogin.Service.UserService;



import java.util.List;
import java.util.Optional;

@RequestMapping("/usuario")
@Controller
public class UserContoller {
    @Autowired
    private UserService service;

    // Http Teste
    @GetMapping("/teste")
    public ResponseEntity<String> testeUsuario() {
        return ResponseEntity.ok(service.testeUsuario());
    }

    // Create
    @PostMapping()
    public ResponseEntity<UsuarioDTO> createUsuario(@RequestBody Usuario data) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.createUsuario(data));
    }

    // Read All
    @GetMapping()
    public ResponseEntity<List<UsuarioDTO>> readAllUsuario() {
        return ResponseEntity.ok(service.readAllUsuario());
    }

    // Read By Id
    @GetMapping("/{id}")
    public ResponseEntity<Optional<UsuarioDTO>> readByUsuario(@PathVariable Long id) {
        if (!service.existUsuario(id)) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(service.readById(id));
    }

    // Update
    @PutMapping("/{id}")
    public ResponseEntity<UsuarioDTO> updateUsuario(
            @RequestBody Usuario data,
            @PathVariable Long id) {

        if (!service.existUsuario(id)) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(service.updateUsuario(id, data));
    }

    // Delete
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUsuario(@PathVariable Long id) {
        if (!service.existUsuario(id)) {
            return ResponseEntity.notFound().build();
        }

        service.deleteUsuario(id);
        return ResponseEntity.noContent().build();
    }
}
