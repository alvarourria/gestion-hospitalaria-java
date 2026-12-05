package unidades;

import personas.Staff;

public class UCI extends Unidad{

	public enum TipoUCI {
		NEONATAL, 
		INFANTIL, 
		ADULTOS
 	}

    private TipoUCI tipoUCI;

    public UCI(String nombre, TipoUCI tipoUCI) {
        super(nombre);
        this.tipoUCI = tipoUCI;
    }

    public TipoUCI getTipoUCI() {
        return tipoUCI;
    }

	public void setTipoUCI(TipoUCI tipoUCI) {
		this.tipoUCI = tipoUCI;
	}
    
}