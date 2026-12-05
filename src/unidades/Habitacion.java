package unidades;

public class Habitacion {
    private int numero;
    private boolean disponible;
    private String idPaciente;

    public Habitacion(int numero, boolean disponible, String idPaciente) {
        this.numero = numero;
        this.disponible = disponible;
        this.idPaciente = idPaciente;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
		this.numero = numero;
	}

	public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public String getIdPaciente() {
        return idPaciente;
    }

    public void setIdPaciente(String idPaciente) {
        this.idPaciente = idPaciente;
    }
}