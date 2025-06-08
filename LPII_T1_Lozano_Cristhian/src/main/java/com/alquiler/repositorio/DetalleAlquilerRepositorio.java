package com.alquiler.repositorio;

import com.alquiler.entidad.DetalleAlquiler;
import jakarta.persistence.*;

public class DetalleAlquilerRepositorio {
    private EntityManagerFactory emf;

    public DetalleAlquilerRepositorio(EntityManagerFactory emf) {
        this.emf = emf;
    }

    public void registrarDetalle(DetalleAlquiler detalle) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(detalle);
            em.getTransaction().commit();
        } catch (Exception ex) {
            em.getTransaction().rollback();
            throw ex;
        } finally {
            em.close();
        }
    }
}
