package org.example;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import org.example.entity.*;
import org.example.service.*;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {

        EntityManagerFactory emf = Persistence.createEntityManagerFactory("academicaPU");
        EntityManager em = emf.createEntityManager();

        CursoService cursoService = new CursoService();
        ProfesorService profesorService = new ProfesorService();
        EstudianteService estudianteService = new EstudianteService();
        InscripcionService inscripcionService = new InscripcionService();

        // Crear curso
        Curso curso = new Curso();
        curso.setNombre("Desarrollo Web");
        curso.setCodigo("DAW101");
        curso.setCreditos(3);
        cursoService.guardar(curso);

        // Crear profesor
        Profesor profesor = new Profesor();
        profesor.setNombre("Christiam Mendoza");
        profesor.setEspecialidad("Backend");
        profesorService.guardar(profesor);

        // Crear estudiante
        Estudiante estudiante = new Estudiante();
        estudiante.setNombre("Juan Pérez");
        estudiante.setEmail("juan@example.com");
        estudiante.setMatricula("A001");
        estudianteService.guardar(estudiante);

        // Crear inscripción
        Inscripcion inscripcion = new Inscripcion();
        inscripcion.setCurso(curso);
        inscripcion.setEstudiante(estudiante);
        inscripcion.setFechaInscripcion(LocalDate.now());
        inscripcion.setEstado(EstadoInscripcion.CONFIRMADA);
        inscripcionService.guardar(inscripcion);

        // Mostrar
        System.out.println("📚 Cursos:");
        cursoService.listar().forEach(c -> System.out.println(c.getNombre()));
        System.out.println("👨‍🏫 Profesores:");
        profesorService.listar().forEach(p -> System.out.println(p.getNombre()));
        System.out.println("👩‍🎓 Estudiantes:");
        estudianteService.listar().forEach(e -> System.out.println(e.getNombre()));
        System.out.println("📝 Inscripciones:");
        inscripcionService.listar().forEach(i ->
                System.out.println(i.getEstudiante().getNombre() + " en " + i.getCurso().getNombre() + " (" + i.getEstado() + ")")
        );
    }
}
