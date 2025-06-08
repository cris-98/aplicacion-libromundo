package com.alquiler.vista;

import com.alquiler.entidad.Cliente;
import com.alquiler.entidad.Pelicula;
import com.alquiler.entidad.Alquiler;
import com.alquiler.entidad.DetalleAlquiler;
import com.alquiler.entidad.EstadoAlquiler;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Date;
import java.util.List;

public class RegistroAlquilerGUI extends JFrame {

    private JComboBox<Cliente> comboClientes;
    private JComboBox<Pelicula> comboPeliculas;
    private JTextField txtCantidad;
    private JTextField txtTotal;
    private JButton btnRegistrar;

    private EntityManagerFactory emf;

    public RegistroAlquilerGUI() {
        emf = Persistence.createEntityManagerFactory("AlquilerPU");

        setTitle("Registro de Alquiler");
        setSize(400, 300);
        setLayout(new GridLayout(6, 2));
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        add(new JLabel("Cliente:"));
        comboClientes = new JComboBox<>();
        add(comboClientes);

        add(new JLabel("Película:"));
        comboPeliculas = new JComboBox<>();
        add(comboPeliculas);

        add(new JLabel("Cantidad:"));
        txtCantidad = new JTextField();
        add(txtCantidad);

        add(new JLabel("Total:"));
        txtTotal = new JTextField();
        txtTotal.setEditable(false);
        add(txtTotal);

        btnRegistrar = new JButton("Registrar Alquiler");
        add(btnRegistrar);

        loadClientes();
        loadPeliculas();

        txtCantidad.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                calcularTotal();
            }
        });

        btnRegistrar.addActionListener(e -> registrarAlquiler());

        setVisible(true);
    }

    private void loadClientes() {
        EntityManager em = emf.createEntityManager();
        List<Cliente> clientes = em.createQuery("SELECT c FROM Cliente c", Cliente.class).getResultList();
        for (Cliente c : clientes) {
            comboClientes.addItem(c);
        }
        em.close();
    }

    private void loadPeliculas() {
        EntityManager em = emf.createEntityManager();
        List<Pelicula> peliculas = em.createQuery("SELECT p FROM Pelicula p", Pelicula.class).getResultList();
        for (Pelicula p : peliculas) {
            comboPeliculas.addItem(p);
        }
        em.close();
    }

    private void calcularTotal() {
        try {
            int cantidad = Integer.parseInt(txtCantidad.getText());
            double total = cantidad * 10.0; // Precio fijo por película
            txtTotal.setText(String.format("%.2f", total));
        } catch (NumberFormatException e) {
            txtTotal.setText("0.00");
        }
    }

    private void registrarAlquiler() {
        try {
            Cliente cliente = (Cliente) comboClientes.getSelectedItem();
            Pelicula pelicula = (Pelicula) comboPeliculas.getSelectedItem();
            int cantidad = Integer.parseInt(txtCantidad.getText());
            double total = Double.parseDouble(txtTotal.getText());

            if (cantidad <= 0) {
                throw new Exception("Cantidad inválida");
            }

            EntityManager em = emf.createEntityManager();
            em.getTransaction().begin();

            Alquiler alquiler = new Alquiler();
            alquiler.setCliente(cliente);
            alquiler.setFecha(new Date());
            alquiler.setTotal(total);
            alquiler.setEstado(EstadoAlquiler.Activo); 
            em.persist(alquiler);
            em.flush(); 

            DetalleAlquiler detalle = new DetalleAlquiler();
            detalle.setAlquiler(alquiler);
            detalle.setPelicula(pelicula);
            detalle.setCantidad(cantidad);
            em.persist(detalle);

            em.getTransaction().commit();
            em.close();

            JOptionPane.showMessageDialog(this, "¡Alquiler registrado correctamente!");

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(RegistroAlquilerGUI::new);
    }
}
