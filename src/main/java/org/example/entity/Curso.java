package org.example.entity;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "curso")

public class Curso {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false)
    private String nombre;

    @Column(nullable = false)
    private String codigo;

    private int creditos;

    @ManyToMany(mappedBy = "cursos")
    private List<Profesor> profesores;

    @OneToMany(mappedBy = "curso")
    private List<Inscripcion> inscripciones;


    public Curso() {
    }

    public Curso(String codigo, int creditos, int id, List<Inscripcion> inscripciones, String nombre, List<Profesor> profesores) {
        this.codigo = codigo;
        this.creditos = creditos;
        this.id = id;
        this.inscripciones = inscripciones;
        this.nombre = nombre;
        this.profesores = profesores;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public int getCreditos() {
        return creditos;
    }

    public void setCreditos(int creditos) {
        this.creditos = creditos;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public List<Inscripcion> getInscripciones() {
        return inscripciones;
    }

    public void setInscripciones(List<Inscripcion> inscripciones) {
        this.inscripciones = inscripciones;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public List<Profesor> getProfesores() {
        return profesores;
    }

    public void setProfesores(List<Profesor> profesores) {
        this.profesores = profesores;
    }
}
