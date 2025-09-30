package Paquete1.Vent.Menu;


import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.*;

public class HistorialMedico extends JFrame {

    private JTextField pacienteTxt;
    private JTextArea historialTxt;
    private JButton btVer, btAgregar, btGuardar, btCerrar;
    private String usuarioLogueado;

    public HistorialMedico(String usuario) {
        this.usuarioLogueado = usuario;
        this.setTitle("Historial Médico - Dr(a). " + usuarioLogueado);
        iniciarComponentes();
    }

    private void iniciarComponentes() {
        setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        setLayout(null);

        JLabel titulo = new JLabel("Historial Médico del Paciente");
        titulo.setFont(new Font("Tahoma", Font.BOLD, 16));
        titulo.setBounds(80, 10, 300, 30);
        add(titulo);

        JLabel pacienteLb = new JLabel("Paciente:");
        pacienteLb.setBounds(30, 60, 100, 25);
        add(pacienteLb);

        pacienteTxt = new JTextField();
        pacienteTxt.setBounds(120, 60, 200, 25);
        add(pacienteTxt);

        btVer = new JButton("Ver Historial");
        btVer.setBounds(340, 60, 120, 25);
        btVer.addActionListener((ActionEvent e) -> {
            cargarHistorial();
        });
        add(btVer);

        historialTxt = new JTextArea();
        JScrollPane scroll = new JScrollPane(historialTxt);
        scroll.setBounds(30, 100, 430, 250);
        add(scroll);

        btAgregar = new JButton("Agregar Nota");
        btAgregar.setBounds(30, 370, 130, 30);
        btAgregar.addActionListener((ActionEvent e) -> {
            historialTxt.append("\n--- Nueva Nota ---\n");
        });
        add(btAgregar);

        btGuardar = new JButton("Guardar");
        btGuardar.setBounds(180, 370, 120, 30);
        btGuardar.addActionListener((ActionEvent e) -> {
            guardarHistorial();
        });
        add(btGuardar);

        btCerrar = new JButton("Cerrar");
        btCerrar.setBounds(320, 370, 120, 30);
        btCerrar.addActionListener((ActionEvent e) -> {
            dispose();
        });
        add(btCerrar);

        setSize(520, 460);
        setLocationRelativeTo(null);
    }

    // --- Cargar historial de archivo ---
    private void cargarHistorial() {
        String paciente = pacienteTxt.getText().trim();
        if (paciente.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese el nombre del paciente");
            return;
        }

        File archivo = new File("historial_" + paciente + ".txt");
        if (!archivo.exists()) {
            historialTxt.setText("No existe historial para " + paciente);
            return;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            historialTxt.setText("");
            String linea;
            while ((linea = br.readLine()) != null) {
                historialTxt.append(linea + "\n");
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error al leer historial");
        }
    }

    // --- Guardar historial en archivo ---
    private void guardarHistorial() {
        String identificacion = pacienteTxt.getText().trim();
        if (identificacion.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese la identificacion del paciente");
            return;
        }

        try (BufferedWriter bw = new BufferedWriter(new FileWriter("historial_" + identificacion + ".txt"))) {
            bw.write(historialTxt.getText());
            JOptionPane.showMessageDialog(this, "Historial guardado para " + identificacion);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error al guardar historial");
        }
    }
}
