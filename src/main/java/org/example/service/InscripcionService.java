package org.example.service;

import jakarta.persistence.*;
import org.example.entity.Inscripcion;
import java.util.List;

public class InscripcionService {
    private final EntityManagerFactory emf = Persistence.createEntityManagerFactory("academicaPU");

    public void guardar(Inscripcion inscripcion) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.persist(inscripcion);
            tx.commit();
        } catch (Exception e) {
            tx.rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    public List<Inscripcion> listar() {
        EntityManager em = emf.createEntityManager();
        return em.createQuery("SELECT i FROM Inscripcion i", Inscripcion.class).getResultList();
    }
}
