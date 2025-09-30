package Paquete1.acciones;
import java.util.Date;

public class Cita {
    private int idCita;
    private Date fecha;
    private String hora;
    private String estado;
    private String observaciones;

    private String descripcion;
    private String formula;
    private String examenes;



    //obtener
    public int obtenerIdCita(){return idCita;}

    public Date obtenerFecha(){return fecha;}

    public String obtenerHora(){return hora;}

    public String obtenerEstado(){return estado;}

    public String obtenerObservaciones(){return observaciones;}


    //modificar
    public void modificarIdCita(int idCita){this.idCita = idCita;}

    public void modificarFecha(Date fecha){this.fecha = fecha;}

    public void modificarHora(String hora){this.hora=hora;}

    public void modificarEstado(String estado){this.estado = estado;}

    public void modificarObservaciones(String observaciones){this.observaciones = observaciones;}



    public Cita(int idCita, Date fecha, String hora) {
        this.idCita = idCita;
        this.fecha = fecha;
        this.hora = hora;
        this.estado = "Pendiente"; // por defecto
    }


    public void registrarAtencion(String descripcion, String formula, String examenes) {
        this.descripcion = descripcion;
        this.formula = formula;
        this.examenes = examenes;
        this.estado = "Atendida";

    }


    //cerrar como inasistencia
    public void registrarInasistencia(String observaciones) {
        this.estado = "Inasistencia";
        this.observaciones = observaciones;
    }

    @Override
    public String toString() {
        return "Cita #" + idCita + " - " + fecha + " " + hora +
                "\nEstado: " + estado +
                (descripcion != null ?
                        "\n--- Atención ---" +
                                "\nDescripción: " + descripcion +
                                "\nFórmula: " + formula +
                                "\nExámenes: " + examenes
                        : "");
    }


}
