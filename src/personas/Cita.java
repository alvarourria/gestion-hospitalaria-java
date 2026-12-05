package personas;

public class Cita {

    private int diaCita;
    private int mesCita;
    private int annoCita;
    private int cita;
    private int turnoCita;
    private String idEspecialista;
    private String idPaciente;
    private String idAlumno;

    public Cita(int diaCita, int mesCita, int annoCita, String idEspecialista, String idPaciente, int cita, boolean alumno, String idAlumno, int turnoCita) {
        if (cita > 10) {
            throw new IllegalArgumentException("El número máximo de citas permitido es 10");
        }
        if (turnoCita != 1 && turnoCita != 2) {
            throw new IllegalArgumentException("El turno de cita debe ser 1 o 2");
        }
        this.diaCita = diaCita;
        this.mesCita = mesCita;
        this.annoCita = annoCita;
        this.idEspecialista = idEspecialista;
        this.idPaciente = idPaciente;
        this.cita = cita;
        this.idAlumno = idAlumno;
        this.turnoCita = turnoCita;
    }

    public int getDiaCita() {
        return diaCita;
    }

    public void setDiaCita(int diaCita) {
        this.diaCita = diaCita;
    }

    public int getMesCita() {
        return mesCita;
    }

    public void setMesCita(int mesCita) {
        this.mesCita = mesCita;
    }

    public int getAnnoCita() {
        return annoCita;
    }

    public void setAnnoCita(int annoCita) {
        this.annoCita = annoCita;
    }

    public String getIdEspecialista() {
        return idEspecialista;
    }

    public void setIdEspecialista(String idEspecialista) {
        this.idEspecialista = idEspecialista;
    }

    public String getIdPaciente() {
        return idPaciente;
    }

    public void setIdPaciente(String idPaciente) {
        this.idPaciente = idPaciente;
    }

    public int getCita() {
		return cita;
	}

	public void setCita(int cita) {
		this.cita = cita;
	}
	
	
	public String getIdAlumno() {
		return idAlumno;
	}

	public void setIdAlumno(String idAlumno) {
		this.idAlumno = idAlumno;
	}
	

	public int getTurnoCita() {
		return turnoCita;
	}

	public void setTurnoCita(int turnoCita) {
		this.turnoCita = turnoCita;
	}

	@Override
	public String toString() {
		return "Cita Fecha de cita: " + diaCita + "/" + mesCita + "/" + annoCita + " con el tutor: " + idEspecialista + " con paciente: " + idPaciente + " y con alumno: " + idAlumno +
				"Turno de la cita, mañana (1), tarde (2): " + turnoCita + " cita número: " + cita;
	}

	// Método para comprobar la fecha
    public int comprobarFecha(int diaCita, int mesCita, int annoCita) {

        int CBi = 0;
        int resto400 = annoCita % 400;
        int resto100 = annoCita % 100;
        int resto4 = annoCita % 4;
        int monthdays;

        // Hallar año bisiesto
        if (resto100 == 0) {
            if (resto400 == 0) {
                CBi = -1;
            } else {
                CBi = 0;
            }
        } else if (resto4 == 0) {
            CBi = -1;
        } else {
            CBi = 0;
        }

        // Obtener días del mes dependiendo de si es año bisiesto o no
        if (((annoCita >= 1601) && (annoCita <= 3000)) && ((mesCita >= 1) && (mesCita <= 12)) && (diaCita > 0)) {
            switch (mesCita) {
                case 1: /*Enero*/
                    monthdays = 31;
                    break;
                case 3: /*Marzo*/
                    monthdays = 31;
                    break;
                case 5: /*Mayo*/
                    monthdays = 31;
                    break;
                case 7: /*Julio*/
                    monthdays = 31;
                    break;
                case 8: /*Agosto*/
                    monthdays = 31;
                    break;
                case 10: /*Octubre*/
                    monthdays = 31;
                    break;
                case 12: /*Diciembre*/
                    monthdays = 31;
                    break;
                case 4: /*Abril*/
                    monthdays = 30;
                    break;
                case 6: /*Junio*/
                    monthdays = 30;
                    break;
                case 9: /*Septiembre*/
                    monthdays = 30;
                    break;
                case 11: /*Noviembre*/
                    monthdays = 30;
                    break;
                case 2: /*Febrero*/
                    if (CBi == 0) {
                        monthdays = 28; // Este mes tiene 28 días si no es bisiesto
                    } else {
                        monthdays = 29; // Este mes tiene 29 días si es bisiesto
                    }
                    break;
                default:
                    monthdays = -1; // Valor que indica un error
                    break;
            }
            
            if(diaCita > monthdays) {
            	monthdays = -1;
            	
            }
            return monthdays;

        } else {
            monthdays = -1; // Esta asignación nos permitirá remitir un error al usuario sobre que la fecha introducida no será válida
            return monthdays;
        }
    }
}