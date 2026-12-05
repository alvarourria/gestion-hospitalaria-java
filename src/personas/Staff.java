package personas;

public class Staff extends Persona{

    //Atributos
    private String idStaff;
    private double salario;
    private int turno;
    private boolean alta;
        
    public Staff(String nombre, String apellido, String idStaff, double salario, int turno, boolean alta){    
        super(nombre, apellido);
        this.idStaff = idStaff;
        this.salario = salario;
        
        // Verificar que el turno sea válido (1, 2 o 3)
        if (turno >= 1 && turno <= 3) {
            this.turno = turno;
        } else {
            throw new IllegalArgumentException("El turno debe ser 1, 2 o 3");
        }
        this.alta = alta;
    }

    public String getIdStaff() {
        return idStaff;
    }

    public void setIdStaff(String idStaff) {
        this.idStaff = idStaff;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    public int getTurno() {
        return turno;
    }


    public void setTurno(int turno) {
        // Verificar que el turno sea válido (1, 2 o 3)
        if (turno >= 1 && turno <= 3) {
            this.turno = turno;
        } else {
            throw new IllegalArgumentException("El turno debe ser 1, 2 o 3");
        }
    }

    public boolean isAlta() {
        return alta;
    }
    
    public void setAlta(boolean alta) {
        this.alta = alta;
    }

	@Override
	public String toString() {
		return "Staff [idStaff=" + idStaff + ", salario=" + salario + ", turno=" + turno + ", alta=" + alta + "]";
	}

    

    

    
}
