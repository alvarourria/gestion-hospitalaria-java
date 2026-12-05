package unidades;

public class Mantenimiento extends Administracion{

	private String idMantenimiento;
	
	public Mantenimiento(String nombre, String idAdministracion, String idMantenimiento) {	
		super(nombre, idAdministracion);
		this.idMantenimiento = idMantenimiento;
	}

	public String getIdMantenimiento() {
		return idMantenimiento;
	}

	public void setIdMantenimiento(String idMantenimiento) {
		this.idMantenimiento = idMantenimiento;
	}

}
