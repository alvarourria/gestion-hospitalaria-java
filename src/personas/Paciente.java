package personas;

public class Paciente extends Persona{

	//Atributos
	private int edad;
	private String historialClinico;
	private String diagnostico;
	private String tratamiento;
	private boolean seguro;
	private boolean ingresado;
	private boolean alta;
	private String idMedico;
	private String idPaciente;
	
	public Paciente(String nombre, String apellido, int edad, String historialClinico, String diagnostico, String tratamiento, boolean seguro, boolean ingresado, String idMedico, String idPaciente, boolean alta){
	    super(nombre, apellido);
	    this.edad = edad;
	    this.historialClinico = historialClinico;
	    this.diagnostico = diagnostico;
	    this.tratamiento = tratamiento;
	    this.seguro = seguro;

	    // Verificar si el paciente está ingresado y dado de baja al mismo tiempo
	    if (ingresado && !alta) {
	        throw new IllegalArgumentException("Error: No se puede crear un paciente ingresado que esté dado de baja.");
	    }

	    this.ingresado = ingresado;
	    this.idMedico = idMedico;
	    this.idPaciente = idPaciente;
	    this.alta = alta;
	}

	public int getEdad() {
		return edad;
	}

	public void setEdad(int edad) {
		this.edad = edad;
	}

	public String getHistorialClinico() {
		return historialClinico;
	}

	public void setHistorialClinico(String historialClinico) {
		this.historialClinico = historialClinico;
	}

	public String getDiagnostico() {
		return diagnostico;
	}

	public void setDiagnostico(String diagnostico) {
		this.diagnostico = diagnostico;
	}

	public String getTratamiento() {
		return tratamiento;
	}

	public void setTratamiento(String tratamiento) {
		this.tratamiento = tratamiento;
	}

	public boolean isSeguro() {
		return seguro;
	}

	public void setSeguro(boolean seguro) {
		this.seguro = seguro;
	}

	public boolean isIngresado() {
		return ingresado;
	}

	public void setIngresado(boolean ingresado) {
		this.ingresado = ingresado;
	}

	public String getIdMedico() {
		return idMedico;
	}

	public void setIdMedico(String idMedico) {
		this.idMedico = idMedico;
	}

	public String getIdPaciente() {
		return idPaciente;
	}

	public void setIdPaciente(String idPaciente) {
		this.idPaciente = idPaciente;
	}

	public boolean isAlta() {
		return alta;
	}

	public void setAlta(boolean alta) {
		this.alta = alta;
	}

	@Override
	public String toString() {
		return "Paciente: "  + idPaciente + "\nNombre: " + getNombre() + "\nApellido: " + getApellido() + "\nEdad: " + edad + "\nHistorial Clinico: " + historialClinico + "\nDiagnostico: " + diagnostico
				+ "\nTratamiento: " + tratamiento + "\nSeguro: " + seguro + "\nIngresado: " + ingresado + "\nAlta: " + alta
				+ "\nMedico: " + idMedico;
	}
	
	
	
}
