package org.zabalburu.dao;

import java.util.List;

import org.zabalburu.domain.Departamento;

public interface DepartamentoDAO {
    Departamento nuevo(Departamento departamento);
    List<Departamento> listarTodos();
}
