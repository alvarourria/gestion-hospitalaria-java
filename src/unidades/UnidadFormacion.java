package unidades;

public class UnidadFormacion extends Unidad{
	
	private boolean ClasePractica; 				//Define si la clase es práctica o de laboratorio.
	public UnidadFormacion(String nombre, boolean ClasePractica){		
		super(nombre);
		this.ClasePractica = ClasePractica;
	}
	public boolean ClasePractica() {
		return ClasePractica;
	}
	public void setPraClasePracticactica(boolean practica) {
		this.ClasePractica = practica;
	}

}
