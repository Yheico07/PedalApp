package PedalApp.PedalApp.servicio;

import PedalApp.PedalApp.modelo.Usuario;

import java.util.List;

public interface IUsuarioServicio {
    public List<Usuario> listarUsuario();

    public Usuario buscarUsuarioPorId(Integer idUsuario);

    public Usuario guardarUsuario(Usuario usuario);

    public void eliminarUsuario(Usuario usuario);
}
