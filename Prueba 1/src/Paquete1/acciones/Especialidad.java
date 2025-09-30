package Paquete1.acciones;

import Paquete1.personas.Medico;

public class Especialidad {
    private String nombre;
    private Medico medico;

    //obtener
    public String obtenerNombre(){
        return nombre;
    }

    //modificar
    public void modificarNombre(String nombre){
        this.nombre = nombre;
    }

    public void asignarMedico(Medico medico){
        this.medico = medico;
    }

}
