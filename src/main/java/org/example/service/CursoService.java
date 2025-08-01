package org.example.service;

import jakarta.persistence.*;
import org.example.entity.Curso;
import java.util.List;

public class CursoService {
    private final EntityManagerFactory emf = Persistence.createEntityManagerFactory("academicaPU");

    public void guardar(Curso curso) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.persist(curso);
            tx.commit();
        } catch (Exception e) {
            tx.rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    public List<Curso> listar() {
        EntityManager em = emf.createEntityManager();
        return em.createQuery("SELECT c FROM Curso c", Curso.class).getResultList();
    }
}
