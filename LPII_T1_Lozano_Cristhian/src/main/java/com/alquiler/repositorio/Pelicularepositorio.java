package com.alquiler.repositorio;

import com.alquiler.entidad.Pelicula;


import jakarta.persistence.*;

import java.util.List;

public class Pelicularepositorio {
    private EntityManagerFactory emf;

    public Pelicularepositorio(EntityManagerFactory emf) {
        this.emf = emf;
    }

    public List<Pelicula> listarTodas() {
        EntityManager em = emf.createEntityManager();
        List<Pelicula> lista = em.createQuery("SELECT p FROM Pelicula p", Pelicula.class).getResultList();
        em.close();
        return lista;
    }

    public Pelicula buscarPorId(int id) {
        EntityManager em = emf.createEntityManager();
        Pelicula pelicula = em.find(Pelicula.class, id);
        em.close();
        return pelicula;
    }
}
