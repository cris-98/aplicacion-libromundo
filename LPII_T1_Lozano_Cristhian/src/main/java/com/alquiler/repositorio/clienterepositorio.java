package com.alquiler.repositorio;

import com.alquiler.entidad.cliente;
import jakarta.persistence.*;

import java.util.List;

public class clienterepositorio {
    private EntityManagerFactory emf;

    public clienterepositorio(EntityManagerFactory emf) {
        this.emf = emf;
    }

    public List<cliente> listarTodos() {
        EntityManager em = emf.createEntityManager();
        List<cliente> lista = em.createQuery("SELECT c FROM Cliente c", cliente.class).getResultList();
        em.close();
        return lista;
    }

    public cliente buscarPorId(int id) {
        EntityManager em = emf.createEntityManager();
        cliente cliente = em.find(cliente.class, id);
        em.close();
        return cliente;
    }
}
