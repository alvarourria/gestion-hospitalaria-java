package personas;

abstract class Persona{

	//Atributos de persona
	private String nombre;
	private String apellido;

	public Persona(String nombre, String apellido){
		this.nombre = nombre;
		this.apellido = apellido;
	}
	
	//Getters y setters
	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getApellido() {
		return apellido;
	}

	public void setApellido(String apellido) {
		this.apellido = apellido;
	}

	@Override
	public String toString() {
		return "persona [nombre=" + nombre + ", apellido=" + apellido + "]";
	}
	
}
