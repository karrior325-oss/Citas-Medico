package Paquete1.Vent;


import Paquete1.Vent.Menu.AtencionPacientes;
import Paquete1.Vent.Menu.CitaAgenda;
import Paquete1.Vent.Menu.HistorialMedico;

import javax.swing.*;
import java.awt.event.ActionEvent;

public class MenuPrincipal extends JFrame {

    private JLabel tituloLb;
    private JButton btAgenda, btPacientes, btDisponibilidad, btSalir;
    private JTextArea mensajesTxt;

    private String usuarioLogueado;

    public MenuPrincipal(String usuario) {
        this.usuarioLogueado = usuario;
        this.setTitle("Menú Principal - Citas Médicas");
        iniciarComponentes();
    }

    private void iniciarComponentes() {
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(null);

        // Título
        tituloLb = new JLabel("Bienvenido al Sistema, Dr(a). " + usuarioLogueado);
        tituloLb.setFont(new java.awt.Font("Tahoma", 1, 16));
        tituloLb.setBounds(60, 20, 400, 30);
        getContentPane().add(tituloLb);



        // Botón Ver agenda
        btAgenda = new JButton("Ver Agenda");
        btAgenda.setBounds(60, 80, 150, 40);
        btAgenda.addActionListener((ActionEvent evt) -> {
            mensajesTxt.append("Mostrando agenda del día...\n");
            CitaAgenda va = new CitaAgenda(usuarioLogueado);
            va.setVisible(true);
        });
        getContentPane().add(btAgenda);




        // Botón historial médico
        JButton btHistorial = new JButton("Historial Médico");
        btHistorial.setBounds(240, 80, 150, 40);
        btHistorial.addActionListener((ActionEvent evt) -> {
            mensajesTxt.append("Buscando Historial Medico...\n");
            HistorialMedico historial = new HistorialMedico(usuarioLogueado);
            historial.setVisible(true);
        });
        getContentPane().add(btHistorial);




        // Botón Atencion Pacientes
        JButton btAtencionPacientes = new JButton("Atender Paciente");
        btAtencionPacientes.setBounds(60, 140, 150, 40);
        btAtencionPacientes.addActionListener((ActionEvent evt) -> {
            mensajesTxt.append("Buscando Historial Medico...\n");
            AtencionPacientes atencionPacientes1 = new AtencionPacientes(usuarioLogueado);
            atencionPacientes1.setVisible(true);
        });
        getContentPane().add(btAtencionPacientes);




        // Botón salir
        btSalir = new JButton("Cerrar Sesión");
        btSalir.setBounds(240, 140, 150, 40);
        btSalir.addActionListener((ActionEvent evt) -> {
            dispose(); // cierra menú
            new Inicio().setVisible(true); // vuelve al login
        });
        getContentPane().add(btSalir);

        // Área de mensajes
        mensajesTxt = new JTextArea();
        JScrollPane scroll = new JScrollPane(mensajesTxt);
        scroll.setBounds(60, 210, 330, 120);
        getContentPane().add(scroll);

        setSize(470, 400);
        setLocationRelativeTo(null);
    }
}
