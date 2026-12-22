package org.zabalburu.dao;

import java.util.List;

import org.zabalburu.domain.Usuario;

public interface UsuarioDAO {
    Usuario nuevo(Usuario usuario);
    List<Usuario> listarTodos();
}
