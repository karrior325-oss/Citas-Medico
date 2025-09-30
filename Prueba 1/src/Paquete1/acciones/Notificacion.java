package Paquete1.acciones;

public class Notificacion {
    private String destinatario;
    private String mensaje;

    //obtener
    public String obtenerDestinatario(){
        return destinatario;
    }

    public String obtenerMensaje(){
        return mensaje;
    }


    //modificar
    public void modificarDestinatario(String destinatario){
        this.destinatario = destinatario;
    }

    public void modificarMensaje(String mensaje) {
        this.mensaje = mensaje;
    }



    public void enviarCorreo(){
    }
}
