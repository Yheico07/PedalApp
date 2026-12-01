package PedalApp.PedalApp.modelo;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_usuario")
    private Integer idUsuario;

    @Column(name = "nombres", length = 75, nullable = false)
    private String nombres;

    @Column(name = "apellidos", length = 75, nullable = false)
    private String apellidos;

    @Column(name = "contrasenia_hash", length = 255, nullable = false)
    private String contraseniaHash;

    @Column(name = "correo", length = 255, nullable = false, unique = true)
    private String correo;

}
