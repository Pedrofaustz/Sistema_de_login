package pedrofaustz.SistemaLogin.DTO;

import lombok.*;

@Getter
@Setter

@NoArgsConstructor
@AllArgsConstructor
public class UsuarioDTO {
    public Long id;
    public String nome;
    public String email;
}
