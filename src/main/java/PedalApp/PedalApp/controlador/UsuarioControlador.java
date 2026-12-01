package PedalApp.PedalApp.controlador;

import PedalApp.PedalApp.modelo.Usuario;
import PedalApp.PedalApp.servicio.UsuarioServicio;
import PedalApp.PedalApp.excepcion.RecursoNoEncontradoExcepcion;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("PedalApp")
@CrossOrigin(value = "http://localhost:3000")
public class UsuarioControlador {

    private static final Logger logger =
            LoggerFactory.getLogger(UsuarioControlador.class);

    @Autowired
    private UsuarioServicio usuarioServicio;

    // Listar todos los usuarios
    @GetMapping("/usuarios") // http://localhost:8080/PedalApp/usuarios
    public List<Usuario> obtenerUsuarios() {
        var usuarios = usuarioServicio.listarUsuario();

        usuarios.forEach(usuario ->
                logger.info(usuario.toString()));

        return usuarios;
    }

    // Registrar un usuario
    @PostMapping("/usuarios")
    public Usuario agregarUsuario(@RequestBody Usuario usuario) {
        logger.info("Usuario a agregar: " + usuario);
        return usuarioServicio.guardarUsuario(usuario);
    }

    // Buscar usuario por ID
    @GetMapping("/usuarios/{id}")
    public ResponseEntity<Usuario> obtenerUsuarioPorId(
            @PathVariable Integer id) {

        Usuario usuario = usuarioServicio.buscarUsuarioPorId(id);

        if (usuario == null) {
            throw new RecursoNoEncontradoExcepcion(
                    "No se encontró el usuario con ID: " + id);
        }

        return ResponseEntity.ok(usuario);
    }

    // Actualizar usuario
    @PutMapping("/usuarios/{id}")
    public ResponseEntity<Usuario> actualizarUsuario(
            @PathVariable Integer id,
            @RequestBody Usuario usuarioRecibido) {

        Usuario usuario = usuarioServicio.buscarUsuarioPorId(id);

        if (usuario == null) {
            throw new RecursoNoEncontradoExcepcion(
                    "No se encontró el usuario con ID: " + id);
        }

        usuario.setNombres(usuarioRecibido.getNombres());
        usuario.setApellidos(usuarioRecibido.getApellidos());
        usuario.setCorreo(usuarioRecibido.getCorreo());

        // Actualizar contraseña únicamente si se recibe una nueva
        if (usuarioRecibido.getContraseniaHash() != null
                && !usuarioRecibido.getContraseniaHash().isBlank()) {
            usuario.setContraseniaHash(
                    usuarioRecibido.getContraseniaHash());
        }

        usuarioServicio.guardarUsuario(usuario);

        return ResponseEntity.ok(usuario);
    }

    // Eliminar usuario
    @DeleteMapping("/usuarios/{id}")
    public ResponseEntity<Map<String, Boolean>> eliminarUsuario(
            @PathVariable Integer id) {

        Usuario usuario = usuarioServicio.buscarUsuarioPorId(id);

        if (usuario == null) {
            throw new RecursoNoEncontradoExcepcion(
                    "No se encontró el usuario con ID: " + id);
        }

        usuarioServicio.eliminarUsuario(usuario);

        Map<String, Boolean> respuesta = new HashMap<>();
        respuesta.put("eliminado", Boolean.TRUE);

        return ResponseEntity.ok(respuesta);
    }
}
