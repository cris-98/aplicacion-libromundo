package com.alquiler.repositorio;

import com.alquiler.entidad.Alquiler;
import jakarta.persistence.*;

public class alquilerrepositorio {
    private EntityManagerFactory emf;

    public alquilerrepositorio(EntityManagerFactory emf) {
        this.emf = emf;
    }

    public void registrarAlquiler(Alquiler alquiler) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(alquiler);
            em.getTransaction().commit();
        } catch (Exception ex) {
            em.getTransaction().rollback();
            throw ex;
        } finally {
            em.close();
        }
    }
}
