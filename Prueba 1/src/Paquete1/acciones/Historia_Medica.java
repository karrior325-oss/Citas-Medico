package Paquete1.acciones;

public class Historia_Medica {
    private String descripcion;
    private String examenes;
    private String receta;

    //obtener
    public String obtenerDescripcion(){
        return descripcion;
    }

    public String obtenerExamenes(){
        return examenes;
    }

    public String obtenerReceta(){
        return examenes;
    }


    //modificar
    public void modificarDescripcion(String descripcion){
        this.descripcion = descripcion;
    }

    public void modificarExamenes(String examenes){
        this.examenes = examenes;
    }

    public void modificarReceta(String receta){
        this.receta = receta;
    }


}
