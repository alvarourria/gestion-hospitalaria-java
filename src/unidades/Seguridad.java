package unidades;

public class Seguridad extends Administracion{
    
	private String idSeguridad;

	
    public Seguridad(String nombre, String idAdministracion, String idSeguridad){
        super(nombre, idAdministracion);
        this.idSeguridad = idSeguridad;
    }


	public String getIdSeguridad() {
		return idSeguridad;
	}


	public void setIdSeguridad(String idSeguridad) {
		this.idSeguridad = idSeguridad;
	}


    
}