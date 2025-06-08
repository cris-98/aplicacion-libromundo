package com.alquiler.entidad;

import jakarta.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "detallealquiler")
public class DetalleAlquiler implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne
    @JoinColumn(name = "id_alquiler", nullable = false)
    private Alquiler alquiler;

    @ManyToOne
    @JoinColumn(name = "id_pelicula", nullable = false)
    private Pelicula pelicula;

    @Column(nullable = false)
    private int cantidad;

    // Getters y Setters

    public int getId() {
        return id;
    }

    public Alquiler getAlquiler() {
        return alquiler;
    }

    public void setAlquiler(Alquiler alquiler) {
        this.alquiler = alquiler;
    }

    public Pelicula getPelicula() {
        return pelicula;
    }

    public void setPelicula(Pelicula pelicula) {
        this.pelicula = pelicula;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    // Opcional: para imprimir en consola o debug
    @Override
    public String toString() {
        return "DetalleAlquiler [id=" + id + ", pelicula=" + pelicula + ", cantidad=" + cantidad + "]";
    }
}
