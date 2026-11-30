package pedrofaustz.SistemaLogin.Entity;

import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "tb_usuario")

@Getter
@Setter

@NoArgsConstructor
@EqualsAndHashCode(of = "id")
public class Usuario {
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Id
    private Long id;

    private String nome;

    @Column(unique = true)
    private String email;

    private String senha;
}
