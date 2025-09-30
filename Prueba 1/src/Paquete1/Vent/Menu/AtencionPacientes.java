package Paquete1.Vent.Menu;

import Paquete1.acciones.Cita;
import Paquete1.personas.Paciente;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class AtencionPacientes extends JFrame {
    private Paciente pacienteobj;
    private Cita citaSeleccionada;

    private JLabel lblPaciente, lblDescripcion, lblFormula, lblExamenes;
    private JTextField txtPaciente;
    private JTextArea txtDescripcion, txtFormula, txtExamenes;
    private JButton btnGuardar, btnCancelar;

    public AtencionPacientes(String paciente) {
        setTitle("Atención de Paciente");
        setSize(500, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        // Panel principal
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // Panel de formulario
        JPanel formPanel = new JPanel(new GridLayout(7, 1, 10, 10));

        lblPaciente = new JLabel("Paciente:");
        txtPaciente = new JTextField(paciente);
        txtPaciente.setEditable(false);

        lblDescripcion = new JLabel("Descripción de la cita:");
        txtDescripcion = new JTextArea(3, 20);
        txtDescripcion.setLineWrap(true);
        txtDescripcion.setWrapStyleWord(true);

        lblFormula = new JLabel("Fórmula médica:");
        txtFormula = new JTextArea(3, 20);
        txtFormula.setLineWrap(true);
        txtFormula.setWrapStyleWord(true);

        lblExamenes = new JLabel("Exámenes recomendados:");
        txtExamenes = new JTextArea(3, 20);
        txtExamenes.setLineWrap(true);
        txtExamenes.setWrapStyleWord(true);

        formPanel.add(lblPaciente);
        formPanel.add(txtPaciente);
        formPanel.add(lblDescripcion);
        formPanel.add(new JScrollPane(txtDescripcion));
        formPanel.add(lblFormula);
        formPanel.add(new JScrollPane(txtFormula));
        formPanel.add(lblExamenes);
        formPanel.add(new JScrollPane(txtExamenes));

        // Botones
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        btnGuardar = new JButton("Guardar");
        btnCancelar = new JButton("Cancelar");

        btnGuardar.addActionListener(this::guardarAtencion);
        btnCancelar.addActionListener(e -> dispose());

        buttonPanel.add(btnGuardar);
        buttonPanel.add(btnCancelar);

        // Agregar al panel principal
        panel.add(formPanel, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        add(panel);
    }

    private void guardarAtencion(ActionEvent e) {
        String descripcion = txtDescripcion.getText();
        String formula = txtFormula.getText();
        String examenes = txtExamenes.getText();

        citaSeleccionada.registrarAtencion(descripcion, formula, examenes);

        JOptionPane.showMessageDialog(this,
                "Atención registrada exitosamente\n\n" + citaSeleccionada,
                "Registro exitoso",
                JOptionPane.INFORMATION_MESSAGE);

        dispose();
    }


}
