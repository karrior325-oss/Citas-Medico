package Paquete1.Vent;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/*//INICIO DE SESION//*/
public class Inicio extends JFrame {

    private JLabel tituloLb, cedulaLb, passLb;
    private JTextField cedulaTxt;
    private JPasswordField passTxt;
    private JButton btLogin, btRegistrar;
    private JTextArea mensajesTxt;

    public Inicio() {
        this.setTitle("Login Médico - Citas Médicas");
        iniciarComponentes();
    }

    private void iniciarComponentes() {
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(null);

        // Titulo
        tituloLb = new JLabel("Autenticación de Médicos");
        tituloLb.setFont(new java.awt.Font("Tahoma", 1, 18));
        tituloLb.setBounds(90, 15, 300, 30);
        getContentPane().add(tituloLb);

        // Label cédula
        cedulaLb = new JLabel("Cédula:");
        cedulaLb.setFont(new java.awt.Font("Verdana", 0, 14));
        cedulaLb.setBounds(40, 70, 150, 25);
        getContentPane().add(cedulaLb);

        // Caja cédula
        cedulaTxt = new JTextField();
        cedulaTxt.setFont(new java.awt.Font("Verdana", 0, 14));
        cedulaTxt.setBounds(150, 70, 180, 25);
        getContentPane().add(cedulaTxt);

        // Label contraseña
        passLb = new JLabel("Contraseña:");
        passLb.setFont(new java.awt.Font("Verdana", 0, 14));
        passLb.setBounds(40, 120, 150, 25);
        getContentPane().add(passLb);

        // Caja contraseña
        passTxt = new JPasswordField();
        passTxt.setFont(new java.awt.Font("Verdana", 0, 14));
        passTxt.setBounds(150, 120, 180, 25);
        getContentPane().add(passTxt);

        // Botón iniciar sesión
        btLogin = new JButton("Iniciar Sesión");
        btLogin.setBounds(60, 180, 150, 30);
        btLogin.addActionListener((ActionEvent evt) -> {
            String usuario = cedulaTxt.getText();
            String password = new String(passTxt.getPassword());
            if (validarUsuario(usuario, password)) {
                mensajesTxt.append("Bienvenido " + usuario + "\n");
                dispose();
                new MenuPrincipal(usuario).setVisible(true);

            } else {
                mensajesTxt.append("Usuario o contraseña incorrectos\n");
            }
        });
        getContentPane().add(btLogin);

        // Botón registrarse
        btRegistrar = new JButton("Registrarse");
        btRegistrar.setBounds(230, 180, 150, 30);
        btRegistrar.addActionListener((ActionEvent evt) -> {
            registrarActionPerformed(evt);
        });
        getContentPane().add(btRegistrar);

        // Área de mensajes
        mensajesTxt = new JTextArea();
        JScrollPane scroll = new JScrollPane(mensajesTxt);
        scroll.setBounds(40, 240, 340, 120);
        getContentPane().add(scroll);

        // Tamaño ventana
        setSize(450, 430);
        setLocationRelativeTo(null);
    }

    // Compara lo enviado con el archivo
    private boolean validarUsuario(String usuario, String password) {
        try (BufferedReader br = new BufferedReader(new FileReader("usuarios.txt"))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split(";");
                if (datos.length == 2 && datos[0].equals(usuario) && datos[1].equals(password)) {
                    return true;
                }
            }
        } catch (IOException e) {
            // Si no existe archivo, aún no hay usuarios
        }
        return false;
    }

    private void registrarActionPerformed(ActionEvent evt) {
        Registrarse registro = new Registrarse();
        registro.setVisible(true);
    }

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new Inicio().setVisible(true));
    }
}
