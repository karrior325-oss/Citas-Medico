package Paquete1.Vent;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.io.*;

public class Registrarse extends JFrame {

    private JLabel tituloLb, cedulaLb, nombreLb, apellidoLb, barrioLb,
            telefonoLb, fechaLb, especialidadLb, passLb;
    private JTextField cedulaTxt, nombreTxt, apellidoTxt, barrioTxt,
            telefonoTxt, fechaTxt;
    private JPasswordField passTxt;
    private JComboBox<String> especialidadCmb;
    private JButton btRegistrar, btCancelar;
    private JTextArea mensajesTxt;

    public Registrarse() {
        this.setTitle("Registro de Médicos - Citas Médicas");
        iniciarComponentes();
    }

    private void iniciarComponentes() {
        setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        getContentPane().setLayout(null);

        // Titulo
        tituloLb = new JLabel("Registro de Médicos");
        tituloLb.setFont(new java.awt.Font("Tahoma", 1, 18));
        tituloLb.setBounds(120, 10, 300, 30);
        getContentPane().add(tituloLb);

        // Labels y campos
        cedulaLb = new JLabel("Identificación:");
        cedulaLb.setBounds(30, 60, 150, 25);
        getContentPane().add(cedulaLb);

        cedulaTxt = new JTextField();
        cedulaTxt.setBounds(160, 60, 200, 25);
        getContentPane().add(cedulaTxt);

        nombreLb = new JLabel("Nombres:");
        nombreLb.setBounds(30, 100, 150, 25);
        getContentPane().add(nombreLb);

        nombreTxt = new JTextField();
        nombreTxt.setBounds(160, 100, 200, 25);
        getContentPane().add(nombreTxt);

        apellidoLb = new JLabel("Apellidos:");
        apellidoLb.setBounds(30, 140, 150, 25);
        getContentPane().add(apellidoLb);

        apellidoTxt = new JTextField();
        apellidoTxt.setBounds(160, 140, 200, 25);
        getContentPane().add(apellidoTxt);

        barrioLb = new JLabel("Barrio:");
        barrioLb.setBounds(30, 180, 150, 25);
        getContentPane().add(barrioLb);

        barrioTxt = new JTextField();
        barrioTxt.setBounds(160, 180, 200, 25);
        getContentPane().add(barrioTxt);

        telefonoLb = new JLabel("Teléfono:");
        telefonoLb.setBounds(30, 220, 150, 25);
        getContentPane().add(telefonoLb);

        telefonoTxt = new JTextField();
        telefonoTxt.setBounds(160, 220, 200, 25);
        getContentPane().add(telefonoTxt);

        fechaLb = new JLabel("Fecha Nacimiento:");
        fechaLb.setBounds(30, 260, 150, 25);
        getContentPane().add(fechaLb);

        fechaTxt = new JTextField("dd/mm/aaaa");
        fechaTxt.setBounds(160, 260, 200, 25);
        getContentPane().add(fechaTxt);

        especialidadLb = new JLabel("Especialidad:");
        especialidadLb.setBounds(30, 300, 150, 25);
        getContentPane().add(especialidadLb);

        especialidadCmb = new JComboBox<>(new String[]{
                "Medicina General", "Pediatría", "Cardiología", "Dermatología", "Ginecología"});
        especialidadCmb.setBounds(160, 300, 200, 25);
        getContentPane().add(especialidadCmb);

        passLb = new JLabel("Contraseña:");
        passLb.setBounds(30, 340, 150, 25);
        getContentPane().add(passLb);

        passTxt = new JPasswordField();
        passTxt.setBounds(160, 340, 200, 25);
        getContentPane().add(passTxt);

        // Botones
        btRegistrar = new JButton("Registrar");
        btRegistrar.setBounds(70, 390, 120, 30);
        btRegistrar.addActionListener((ActionEvent evt) -> {
            registrarActionPerformed();
        });
        getContentPane().add(btRegistrar);

        btCancelar = new JButton("Cancelar");
        btCancelar.setBounds(220, 390, 120, 30);
        btCancelar.addActionListener((ActionEvent evt) -> {
            dispose(); // cerrar ventana
        });
        getContentPane().add(btCancelar);

        // Área de mensajes
        mensajesTxt = new JTextArea();
        JScrollPane scroll = new JScrollPane(mensajesTxt);
        scroll.setBounds(30, 440, 360, 120);
        getContentPane().add(scroll);

        // Tamaño ventana
        setSize(430, 620);
        setLocationRelativeTo(null);
    }

    private void registrarActionPerformed() {
        String cedula = cedulaTxt.getText().trim();
        String nombre = nombreTxt.getText().trim();
        String apellido = apellidoTxt.getText().trim();
        String barrio = barrioTxt.getText().trim();
        String telefono = telefonoTxt.getText().trim();
        String fecha = fechaTxt.getText().trim();
        String especialidad = (String) especialidadCmb.getSelectedItem();
        String pass = new String(passTxt.getPassword()).trim();

        if (cedula.isEmpty() || nombre.isEmpty() || apellido.isEmpty() || pass.isEmpty()) {
            mensajesTxt.append("Error: faltan datos obligatorios\n");
            return;
        }

        if (usuarioExiste(cedula)) {
            JOptionPane.showMessageDialog(this, "El usuario ya existe");
            return;
        }

        // Guardar cedula y contraseña para el login
        guardarUsuario(cedula, pass);

        // (Opcional) guardar más datos en otro archivo si quieres
        mensajesTxt.append("Registrado médico: " + nombre + " " + apellido +
                " (" + especialidad + ")\n");
        JOptionPane.showMessageDialog(this, "Médico registrado con éxito");
        dispose(); // cerrar ventana
    }

    private boolean usuarioExiste(String usuario) {
        try (BufferedReader br = new BufferedReader(new FileReader("usuarios.txt"))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split(";");
                if (datos.length >= 1 && datos[0].equals(usuario)) {
                    return true;
                }
            }
        } catch (IOException e) {
            // Si no existe archivo, aún no hay usuarios
        }
        return false;
    }

    private void guardarUsuario(String usuario, String password) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("usuarios.txt", true))) {
            bw.write(usuario + ";" + password);
            bw.newLine();
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error al guardar usuario");
        }
    }



    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new Registrarse().setVisible(true));
    }
}
