package org.zabalburu.domain;

import java.time.LocalDate;

public class Usuario {
    private Integer id;
    private String nombre;
    private Departamento departamento;
    private LocalDate fechaAlta;
    private double sueldo;
    private String password;
    public double getSueldo() {
        return sueldo;
    }
    public void setSueldo(double sueldo) {
        this.sueldo = sueldo;
    }
    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }
    public Usuario() {
    }
    public Usuario(String nombre, Departamento departamento, LocalDate fechaAlta) {
        this.nombre = nombre;
        this.departamento = departamento;
        this.fechaAlta = fechaAlta;
    }
    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public Departamento getDepartamento() {
        return departamento;
    }
    public void setDepartamento(Departamento departamento) {
        this.departamento = departamento;
    }
    public LocalDate getFechaAlta() {
        return fechaAlta;
    }
    public void setFechaAlta(LocalDate fechaAlta) {
        this.fechaAlta = fechaAlta;
    }
    @Override
    public String toString() {
        return "Usuario [id=" + id + ", nombre=" + nombre + ", departamento=" + departamento + ", fechaAlta="
                + fechaAlta + ", sueldo=" + sueldo + ", password=" + password + "]";
    }
    
    
}
