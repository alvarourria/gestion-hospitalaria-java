package unidades;

import java.util.ArrayList;

import personas.Alumno;

public class Administracion extends Unidad{
    
	private String idAdministracion;
	
    public Administracion(String nombre, String idAdministracion){
        super(nombre);
        this.idAdministracion = idAdministracion;
    }

	public String getIdAdministracion() {
		return idAdministracion;
	}

	public void setIdAdministracion(String idAdministracion) {
		this.idAdministracion = idAdministracion;
	}
    
    
}