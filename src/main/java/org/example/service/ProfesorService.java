package org.example.service;

import jakarta.persistence.*;
import org.example.entity.Profesor;
import java.util.List;

public class ProfesorService {
    private final EntityManagerFactory emf = Persistence.createEntityManagerFactory("academicaPU");

    public void guardar(Profesor profesor) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.persist(profesor);
            tx.commit();
        } catch (Exception e) {
            tx.rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    public List<Profesor> listar() {
        EntityManager em = emf.createEntityManager();
        return em.createQuery("SELECT p FROM Profesor p", Profesor.class).getResultList();
    }
}
