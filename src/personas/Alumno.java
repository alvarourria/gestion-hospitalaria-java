package personas;

import unidades.*;

public class Alumno extends Persona{

    //Atributos
    private String idTutor;
    private String idAlumno;
    private int curso;
    private String universidad;
//    private String especialidad;     //Plantear que se pueda asumir la especialidad según la especialidad del tutor que se le tenga asignado.
    private UnidadFormacion uformacion;
    
    public Alumno(String nombre, String apellido, int curso, String idAlumno,  String idTutor, String universidad, UnidadFormacion uformacion){
        super(nombre, apellido);
        this.idAlumno = idAlumno;
        this.idTutor = idTutor;
        this.curso = curso;
        this.universidad = universidad;
        this.uformacion = uformacion;
    }


    public String getIdMedico() {
		return idTutor;
	}


	public void setIdMedico(String idMedico) {
		this.idTutor = idMedico;
	}


	public String getIdAlumno() {
        return idAlumno;
    }


    public void setIdAlumno(String idAlumno) {
        this.idAlumno = idAlumno;
    }


    public int getCurso() {
        return curso;
    }


    public void setCurso(int curso) {
        this.curso = curso;
    }


    public String getUniversidad() {
        return universidad;
    }


    public void setUniversidad(String universidad) {
        this.universidad = universidad;
    }


	public UnidadFormacion getUformacion() {
		return uformacion;
	}


	public void setUformacion(UnidadFormacion uformacion) {
		this.uformacion = uformacion;
	}
    
    

}