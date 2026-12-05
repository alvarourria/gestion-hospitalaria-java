package unidades;

import personas.Staff;

abstract class Unidad {

    //Atributos
    private String nombre;
    
    public Unidad(String nombre) {        
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

}
