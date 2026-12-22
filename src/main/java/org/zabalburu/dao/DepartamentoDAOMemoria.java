package org.zabalburu.dao;

import java.util.ArrayList;
import java.util.List;

import org.zabalburu.domain.Departamento;

public class DepartamentoDAOMemoria implements DepartamentoDAO{
    private final List<Departamento> departamentos = new ArrayList<>();
    @Override
    public Departamento nuevo(Departamento departamento) {
        Integer id = 1;
        if (!departamentos.isEmpty()){
            id = departamentos.getLast().getId() + 1;
        }
        departamento.setId(id);
        departamentos.add(departamento);
        return departamento;
    }

    @Override
    public List<Departamento> listarTodos() {
        return new ArrayList<>(departamentos);
    }

}
