package unidades;

public class Limpieza extends Administracion{
    
	private String idLimpieza;

	
    public Limpieza(String nombre, String idAdministracion, String idLimpieza){
        super(nombre, idAdministracion);
        this.idLimpieza = idLimpieza;
    }

	public String getIdLimpieza() {
		return idLimpieza;
	}

	public void setIdLimpieza(String idLimpieza) {
		this.idLimpieza = idLimpieza;
	}
    
}
