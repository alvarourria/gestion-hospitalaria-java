package unidades;

import personas.Staff;

public class ConsultasExternas extends Unidad{
    
    public enum Especialidad {
        APARATO_DIGESTIVO,
        CARDIOLOGIA,
        CIRUGIA_GENERAL,
        DERMATOLOGIA,
        MEDICINA_INTERNA,
        OFTALMOLOGIA,
        ONCOLOGIA,
        PSIQUIATRIA,
        TRAUMATOLOGIA
    }
    
    //ATRIBUTOS
    public Especialidad especialidad;
    
    //CONSTRCUTOR
    public ConsultasExternas (String nombre, Especialidad especialidad) {
        super(nombre);
        this.especialidad = especialidad;
    }
    
    //METODOS
    public void setEspecialidad (Especialidad especialidad) {
        this.especialidad=especialidad;
    }
    
    public Especialidad getEspecialidad () {
        return this.especialidad;
    }
    
}