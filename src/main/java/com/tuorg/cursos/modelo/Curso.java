package com.tuorg.cursos.modelo;

public class Curso {

    private int id_curso;
    private String nombre;
    private String descripcion;
    private String estado;

    //constructor vacio
    public Curso() {
    }

    //constructor con parametros

    public Curso(int id_curso, String nombre, String descripcion, String estado) {
        this.id_curso = id_curso;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.estado = estado;
    }

    //getters y setters

    public int getId_curso() {
        return id_curso;
    }

    public void setId_curso(int id_curso) {
        this.id_curso = id_curso;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
