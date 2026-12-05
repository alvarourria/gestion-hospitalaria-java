package unidades;

public class DocumentacionClinica extends Administracion{
    
	private String idDocumentacion;

	
    public DocumentacionClinica(String nombre, String idAdministracion, String idDocumentacion){
        super(nombre, idAdministracion);
        this.idDocumentacion = idDocumentacion;
    }


	public String getIdDocumentacion() {
		return idDocumentacion;
	}


	public void setIdDocumentacion(String idDocumentacion) {
		this.idDocumentacion = idDocumentacion;
	}

    
    
}