package Paquete1.personas;

import Paquete1.acciones.Cita;

import java.util.Date;
import java.util.List;

public class Medico extends Cita {
    private String cedula;
    private String nombre;
    private String apellido;
    private String barrio;
    private String telefono;
    private Date fechaNacimiento;
    private String especialidad;
    private String contraseña;
    private Cita cita;

    public Medico(int idCita, Date fecha, String hora) {
        super(idCita, fecha, hora);
    }

    //obtener
    public String obtenerCedula(){
        return cedula;
    }

    public String obtenerNombre(){
        return nombre;
    }

    public String obtenerApellido(){
        return apellido;
    }

    public String obtenerBarrio(){
        return barrio;
    }

    public String obtenerTelefono(){
        return telefono;
    }

    public Date obtenerFechaNacimiento(){
        return fechaNacimiento;
    }

    public String obtenerEspecialidad(){
        return especialidad;
    }

    public String obtenerContraseña(){
        return contraseña;
    }


    //modificar

    public void modificarCedula(String cedula){
        this.cedula = cedula;
    }

    public void modificarNombre(String nombre){
        this.nombre = nombre;
    }

    public void modificarApellido(String apellido) {
        this.apellido = apellido;
    }

    public void modificarBarrio(String barrio){
        this.barrio = barrio;
    }

    public void modificarTelefono(String telefono){
        this.telefono = telefono;
    }

    public void modificarFechaNacimiento (Date fechaNacimiento){
        this.fechaNacimiento = fechaNacimiento;
    }

    public void modificarEspecialidades (String especialidades){
        this.especialidad = especialidades;
    }

    public void modificarContraseña (String contraseña){
        this.contraseña = contraseña;
    }



    public boolean autenticar (String cedula , String contraseña){
        this.cedula = cedula;
        this.contraseña = contraseña;
        return false;
    }

    public void registrar(){
    }

    public List<Cita> verAgenda(Date fecha){
        this.modificarFecha(fecha);
        return null;
    }

    public void atenderCita(Cita cita){
        this.cita = cita;
    }

    public void cerrarCita(Cita cita , String estado){
        this.cita = cita;
        this.modificarEstado(estado);
    }

    public List<Cita> consultarHistorial(Date fecha){
        this.modificarFecha(fecha);
        return null;

    }


}

