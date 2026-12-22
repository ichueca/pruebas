package org.zabalburu;

import org.zabalburu.controller.UsuarioController;
import org.zabalburu.dao.DepartamentoDAO;
import org.zabalburu.dao.DepartamentoDAOMemoria;
import org.zabalburu.dao.UsuarioDAO;
import org.zabalburu.dao.UsuarioDAOMemoria;
import org.zabalburu.view.RegistroView;


public class App {
    public static void main(String[] args) {
        DepartamentoDAO departamentoDAO = new DepartamentoDAOMemoria();
        UsuarioDAO usuarioDAO = new UsuarioDAOMemoria();
        UsuarioController controlador = new UsuarioController(usuarioDAO, departamentoDAO);
        inicializarDatos(controlador);
        new RegistroView(controlador);
    }

    private static void inicializarDatos(UsuarioController controller) {
        controller.nuevoDepartamento("Compras");
        controller.nuevoDepartamento("Administración");
        controller.nuevoDepartamento("Dirección");
        controller.nuevoDepartamento( "RRHH");
        controller.nuevoDepartamento( "Comercial");
    }

    
}
