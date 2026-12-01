package PedalApp.PedalApp.repositorio;

import PedalApp.PedalApp.modelo.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepositorio extends JpaRepository<Usuario, Integer> {
}
