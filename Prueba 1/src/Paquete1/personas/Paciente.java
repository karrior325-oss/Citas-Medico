package Paquete1.personas;

import Paquete1.acciones.Cita;

import java.util.ArrayList;
import java.util.List;

public class Paciente {

    private String identificacion;
    private String nombre;
    private String apellido;
    private int edad;
    private String correo;


    //obtener
    public String obtenerIdentificacion(){return identificacion;}

    public String obtenerNombre(){return nombre;}

    public String obtenerApellido(){return apellido;}

    public int obtenerEdad(){return edad;}

    public String obtenerCorreo(){return correo;}



    //modificar
    public void modificarIdentificacion(String identificacion){this.identificacion = identificacion;}

    public void modificarNombre(String nombre){this.nombre = nombre;}

    public void modificarApellido(String apellido){this. apellido=apellido;}

    public void modificarEdad(int edad){this.edad = edad;}

    public void modificarCorreo(String correo){this.correo = correo;}


    public void obtenerDatos(){
        System.out.println("Paciente: " + nombre + " " + apellido +
                " ID: " + identificacion +
                " Edad: " + edad +
                " Correo: " + correo);
    }





// aqui se le agrega el historial de Citas
    private List<Cita> citas;

    public Paciente(){
        this.citas = new ArrayList<>();
    }

    public void agregarCita(Cita cita) {
        citas.add(cita);
    }

    public List<Cita> obtenerCitas() {
        return citas;
    }



}
