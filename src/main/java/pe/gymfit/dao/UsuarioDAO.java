package pe.gymfit.dao;

import java.util.Optional;
import pe.gymfit.modelo.Usuario;

public interface UsuarioDAO {
    Optional<Usuario> buscarPorUsername(String username);
}
