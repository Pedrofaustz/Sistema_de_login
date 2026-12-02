package pedrofaustz.SistemaLogin.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import pedrofaustz.SistemaLogin.DTO.LoginRequestDTO;
import pedrofaustz.SistemaLogin.DTO.UsuarioDTO;
import pedrofaustz.SistemaLogin.Service.UserService;

@RestController
@RequestMapping("/auth")
public class AuthController {
    @Autowired
    private UserService service;

    @PostMapping("/login")
    private ResponseEntity<Boolean> login(@RequestBody LoginRequestDTO data){
        String email = data.getEmail();
        String senha = data.getSenha();

        return ResponseEntity.ok().body(service.startLogin(email, senha));
    }
}