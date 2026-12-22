package org.zabalburu.controller;

import java.util.List;

import org.zabalburu.dao.DepartamentoDAO;
import org.zabalburu.dao.UsuarioDAO;
import org.zabalburu.domain.Departamento;
import org.zabalburu.domain.Usuario;

public class UsuarioController {
    private final UsuarioDAO usuarioDAO;
    private final DepartamentoDAO departamentoDAO;
    public UsuarioController(UsuarioDAO usuarioDAO, DepartamentoDAO departamentoDAO) {
        this.usuarioDAO = usuarioDAO;
        this.departamentoDAO = departamentoDAO;
    }
    public List<Departamento> getDepartamentos(){
        return departamentoDAO.listarTodos();
    }
    public Usuario login(String usuario, String password){
        for(Usuario us : usuarioDAO.listarTodos()){
            if (us.getNombre().equalsIgnoreCase(usuario)
                && us.getPassword().equals(password)){
                    return us;
            }
        }
        return null;
    }

    public void nuevoDepartamento(String nombre){
        int id = 1;
        List<Departamento> deps = departamentoDAO.listarTodos();
        if (deps.size() > 0){
            id = deps.get(deps.size()-1).getId() + 1;
        }
        Departamento nuevo = new Departamento(id, nombre);
        departamentoDAO.nuevo(nuevo);
    }
}
