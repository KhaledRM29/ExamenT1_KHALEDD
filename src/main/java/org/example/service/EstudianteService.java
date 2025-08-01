package org.example.service;

import jakarta.persistence.*;
import org.example.entity.Estudiante;
import java.util.List;

public class EstudianteService {
    private final EntityManagerFactory emf = Persistence.createEntityManagerFactory("academicaPU");

    public void guardar(Estudiante estudiante) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.persist(estudiante);
            tx.commit();
        } catch (Exception e) {
            tx.rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    public List<Estudiante> listar() {
        EntityManager em = emf.createEntityManager();
        return em.createQuery("SELECT e FROM Estudiante e", Estudiante.class).getResultList();
    }
}
