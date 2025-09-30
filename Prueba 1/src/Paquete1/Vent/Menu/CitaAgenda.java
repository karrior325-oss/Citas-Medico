package Paquete1.Vent.Menu;

import Paquete1.acciones.Cita;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.Date;
import java.util.Vector;

public class CitaAgenda extends JFrame {

    private JTable tablaAgenda;
    private DefaultTableModel modelo;
    private String usuarioLogueado;

    public CitaAgenda(String usuario) {
        this.usuarioLogueado = usuario;
        this.setTitle("Agenda del Día - Dr(a). " + usuarioLogueado);
        iniciarComponentes();
        cargarCitasPorDefecto(); // citas ejemplo
    }

    private void iniciarComponentes() {
        setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        // Columnas de la tabla
        modelo = new DefaultTableModel();
        modelo.addColumn("Hora");
        modelo.addColumn("Cita");

        // Crear filas de horas (08:00 a 18:00)
        for (int hora = 8; hora <= 18; hora++) {
            String horaTexto = String.format("%02d:00", hora);
            Vector<String> fila = new Vector<>();
            fila.add(horaTexto);
            fila.add(""); // espacio vacío para la cita
            modelo.addRow(fila);
        }

        // Tabla agenda
        tablaAgenda = new JTable(modelo);
        tablaAgenda.setRowHeight(40); // más alto para parecer agenda
        tablaAgenda.getColumnModel().getColumn(0).setMaxWidth(80); // ancho columna hora

        JScrollPane scroll = new JScrollPane(tablaAgenda);
        add(scroll, BorderLayout.CENTER);

        setSize(500, 600);
        setLocationRelativeTo(null);
    }

    // --- Citas por defecto para el día ---
    private void cargarCitasPorDefecto() {

        agregarCita("09:00", "Identificacion: 123  -  Paciente: Herlinda Merchan - Edad: 63");
        agregarCita("11:00", "Identificacion: 456  -  Paciente: Luis Romero - Edad: 70");
        agregarCita("15:00", "Identificacion: 678  -  Paciente: Silvia Alvis - Edad: 48");
    }

    // Método auxiliar para poner una cita en la tabla
    private void agregarCita(String hora, String detalle) {
        for (int i = 0; i < modelo.getRowCount(); i++) {
            if (modelo.getValueAt(i, 0).equals(hora)) {
                modelo.setValueAt(detalle, i, 1);
            }
        }
    }


}
