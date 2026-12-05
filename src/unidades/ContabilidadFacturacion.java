package unidades;

public class ContabilidadFacturacion extends Administracion{
    
	private String idContabilidad;

	
    public ContabilidadFacturacion(String nombre, String idAdministracion, String idContabilidad){
        super(nombre, idAdministracion);
        this.idContabilidad = idContabilidad;
    }


	public String getIdContabilidad() {
		return idContabilidad;
	}


	public void setIdContabilidad(String idContabilidad) {
		this.idContabilidad = idContabilidad;
	}


    
}
