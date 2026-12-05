package unidades;

public class RecursosHumanos extends Administracion{
    
	private String idRRHH;

	
    public RecursosHumanos(String nombre, String idAdministracion, String idRRHH){
        super(nombre, idAdministracion);
        this.idRRHH = idRRHH;
    }


	public String getIdRRHH() {
		return idRRHH;
	}


	public void setIdRRHH(String idRRHH) {
		this.idRRHH = idRRHH;
	}

    
    
}

