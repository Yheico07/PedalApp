
package PedalApp.PedalApp;

import PedalApp.PedalApp.modelo.Usuario;
import PedalApp.PedalApp.servicio.UsuarioServicio;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;
import java.util.Scanner;

@SpringBootApplication
public class PedalAppApplication implements CommandLineRunner {

	@Autowired
	private UsuarioServicio usuarioServicio;

	private static final Logger logger =
			LoggerFactory.getLogger(PedalAppApplication.class);

	String nl = System.lineSeparator();

	public static void main(String[] args) {
		SpringApplication.run(PedalAppApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		pedalApp();
	}

	private void pedalApp() {

		logger.info(nl + "*** Aplicación PedalApp ***" + nl);

		boolean salir = false;

		Scanner consola = new Scanner(System.in);

		while (!salir) {
			try {
				var opcion = mostrarMenu(consola);
				salir = ejecutarOpciones(consola, opcion);

			} catch (Exception e) {
				logger.error("Error: " + e.getMessage());
			}

			logger.info(nl);
		}
	}

	// Mostrar menú principal
	private int mostrarMenu(Scanner consola) {

		logger.info(nl + """
                ------- PEDALAPP -------
                1. Listar usuarios
                2. Buscar usuario por ID
                3. Registrar usuario
                4. Modificar usuario
                5. Eliminar usuario
                6. Salir
                Selecciona una opción:\s""");

		return Integer.parseInt(consola.nextLine());
	}

	// Ejecutar opciones del menú
	private boolean ejecutarOpciones(Scanner consola, int opcion) {

		boolean salir = false;

		switch (opcion) {

			case 1 -> {
				// Listar usuarios
				logger.info(nl + "--- Listado de usuarios ---");

				List<Usuario> usuarios = usuarioServicio.listarUsuario();

				if (usuarios.isEmpty()) {
					logger.info("No hay usuarios registrados.");
				} else {
					usuarios.forEach(usuario ->
							logger.info(nl + usuario.toString()));
				}
			}

			case 2 -> {
				// Buscar usuario por ID
				logger.info(nl + "--- Buscar usuario por ID ---" + nl);

				logger.info("Introduce el ID del usuario:");

				int idUsuario = Integer.parseInt(consola.nextLine());

				Usuario usuario =
						usuarioServicio.buscarUsuarioPorId(idUsuario);

				if (usuario != null) {
					logger.info("Usuario encontrado: " + usuario);
				} else {
					logger.info("No se encontró el usuario con ID: " + idUsuario);
				}
			}

			case 3 -> {
				// Registrar usuario
				logger.info(nl + "--- Registrar usuario ---" + nl);

				logger.info("Introduce los nombres:");
				String nombres = consola.nextLine();

				logger.info("Introduce los apellidos:");
				String apellidos = consola.nextLine();

				logger.info("Introduce el correo electrónico:");
				String correo = consola.nextLine();

				logger.info("Introduce la contraseña:");
				String contrasenia = consola.nextLine();

				Usuario nuevoUsuario = new Usuario();

				nuevoUsuario.setNombres(nombres);
				nuevoUsuario.setApellidos(apellidos);
				nuevoUsuario.setCorreo(correo);

				// IMPORTANTE: Aquí se debe aplicar BCrypt
				// antes de guardar la contraseña.
				nuevoUsuario.setContraseniaHash(contrasenia);

				usuarioServicio.guardarUsuario(nuevoUsuario);

				logger.info("Usuario registrado correctamente.");
			}

			case 4 -> {
				// Modificar usuario
				logger.info(nl + "--- Modificar usuario ---" + nl);

				logger.info("Introduce el ID del usuario:");
				int idUsuario = Integer.parseInt(consola.nextLine());

				Usuario usuario =
						usuarioServicio.buscarUsuarioPorId(idUsuario);

				if (usuario != null) {

					logger.info("Introduce los nuevos nombres:");
					String nombres = consola.nextLine();

					logger.info("Introduce los nuevos apellidos:");
					String apellidos = consola.nextLine();

					logger.info("Introduce el nuevo correo:");
					String correo = consola.nextLine();

					logger.info("Introduce la nueva contraseña (deja vacío para conservarla):");
					String contrasenia = consola.nextLine();

					usuario.setNombres(nombres);
					usuario.setApellidos(apellidos);
					usuario.setCorreo(correo);

					if (!contrasenia.isBlank()) {
						usuario.setContraseniaHash(contrasenia);
					}

					usuarioServicio.guardarUsuario(usuario);

					logger.info("Usuario actualizado correctamente.");

				} else {
					logger.info("Usuario no encontrado.");
				}
			}

			case 5 -> {
				// Eliminar usuario
				logger.info(nl + "--- Eliminar usuario ---" + nl);

				logger.info("Introduce el ID del usuario:");
				int idUsuario = Integer.parseInt(consola.nextLine());

				Usuario usuario =
						usuarioServicio.buscarUsuarioPorId(idUsuario);

				if (usuario != null) {

					usuarioServicio.eliminarUsuario(usuario);

					logger.info("Usuario eliminado correctamente.");

				} else {
					logger.info("Usuario no encontrado.");
				}
			}

			case 6 -> {
				logger.info(nl + "¡Gracias por utilizar PedalApp!");
				salir = true;
			}

			default -> logger.info("Opción inválida: " + opcion);
		}

		return salir;
	}
}

