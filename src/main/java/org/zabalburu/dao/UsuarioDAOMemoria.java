package org.zabalburu.dao;

import java.util.ArrayList;
import java.util.List;

import org.zabalburu.domain.Usuario;

public class UsuarioDAOMemoria implements UsuarioDAO{
    private final List<Usuario> usuarios = new ArrayList<>();

    @Override
    public Usuario nuevo(Usuario usuario) {
        Integer id = 1;
        if (!usuarios.isEmpty()){
            id = usuarios.getLast().getId() + 1;
        }
        usuario.setId(id);
        usuarios.add(usuario);
        return usuario;
    }

    @Override
    public List<Usuario> listarTodos() {
        return new ArrayList<>(usuarios);
    }

}
