package personas;
import unidades.Administracion;
import unidades.UnidadFormacion;
import java.util.List;
import java.util.Arrays;
import java.util.ArrayList;
import java.util.Scanner;

public class Gerencia extends NoSanitario{

    //Atributos
    private Administracion administracion;
    private String nombre;
    private UnidadFormacion uformacion;
    
    public Gerencia(String nombre, String apellido, String idStaff, double salario, int turno, boolean alta){
        
        super(nombre, apellido, idStaff, salario, turno, alta);
        this.administracion = administracion;

    }

    public Administracion getAdministracion() {            //Método que nos sirve para asociar la clase Gerencia a Administración la cual tiene unos métodos que les permiten gestionar el resto del staff.
        return administracion;
    }

    public void setAdministracion(Administracion administracion) {
        this.administracion = administracion;
    }

    //La función altaPersonal crea de 0 un integrante del personal del hospital
    public static void altaPersonal(ArrayList<Staff> listaStaff, ArrayList<Medico> listaMedicos, ArrayList<Enfermero> listaEnfermeros, ArrayList<Gerencia> listaGerentes){
        
    	Scanner scanner = new Scanner(System.in);
        boolean datosCorrectos = false;
        boolean staffExiste = false;
        boolean staffAlta = false;
        String codigo = "";

        do {
            
        	System.out.println("\t╔════════════════════════════════════╗");
        	System.out.println("\t║          Alta Trabajadores         ║");
        	System.out.println("\t╚════════════════════════════════════╝");
        	
            System.out.println("Introduce el nombre:");
            String nombre = scanner.nextLine();

            System.out.println("Introduce el apellido:");
            String apellido = scanner.nextLine();
            
            
            // Validar nombre y apellido
            if (!nombre.matches("[a-zA-Z]+") || !apellido.matches("[a-zA-Z]+")) {
                System.out.println("El nombre y el apellido no pueden contener números ni caracteres especiales. Por favor, inténtalo de nuevo.");
                scanner.nextLine(); // Limpiar el buffer del scanner
                continue;
            }            

            System.out.println("Introduce el ID del personal (debe empezar con uno de los prefijos SNG, SSM, SSE y luego seguido de hasta 3 números):");
            String idStaff = scanner.nextLine().toUpperCase();
           
            // Validar ID del personal
            String[] prefijos = {"SSM", "SSE", "SNG"};
            boolean idValido = false;
            for (String prefijo : prefijos) {
                if (idStaff.startsWith(prefijo)) {
                    idValido = true;
                    break;
                }
            }
            if (!idValido || !idStaff.substring(3).matches("\\d{1,3}")) {
                System.out.println("El ID del personal no es válido. Debe comenzar con uno de los prefijos y luego seguido de hasta 3 números. Por favor, inténtalo de nuevo.");
                scanner.nextLine(); // Limpiar el buffer del scanner
                continue;
            }

            //Comprobar que existe el trabajador (mediante su id).
            for(Staff staff : listaStaff) {            	
            	if(staff.getIdStaff().equals(idStaff)){
            		staffExiste = true;
            		staffAlta = staff.isAlta();
            		break;
            	}            	
            }
            
            //System.out.println("Existe Staff: " + staffExiste);
            //System.out.println("Staff de alta: " + staffAlta);

            System.out.println("Introduce el salario:");
            double salario = scanner.nextDouble();

            System.out.println("Introduce el turno (1: Mañana, 2: Tarde, 3: Noche):");
            int turno = scanner.nextInt();
            
            // Validar turno
            if (turno < 1 || turno > 3) {
                System.out.println("El turno debe ser 1 (mañana), 2 (tarde) o 3 (noche). Por favor, inténtalo de nuevo.");
                scanner.nextLine(); // Limpiar el buffer del scanner
                continue;
            }

            if((staffExiste)&&(!staffAlta)) {	//Si el miembro del staff existe y no está dado de alta se le da de alta
            	
            	//Recorrer array staff
                for(Staff staff : listaStaff) {            	
                	if(staff.getIdStaff().equals(idStaff)){
                		staff.setAlta(true);
                		break;
                	}            	
                }
            	System.out.println("El trabajador con el id: " + idStaff + " estaba registrado pero dado de baja, se le ha vuelto a dar de alta" );
            	
            }else if (!staffExiste){
                // Si llegamos aquí, todos los datos son válidos
                datosCorrectos = true;
                codigo = idStaff.substring(0, 3);     //substring almacena el código numérico de cada integrante del hospital.
                codigo = codigo.toUpperCase();
                
                // Crear una instancia del personal correspondiente
                if (codigo.equals("SSM")) {
                	listaMedicos.add(new Medico(nombre, apellido, idStaff, salario, turno, true));			// Por ejemplo, puedes asignar el campo de alta como true por defecto
                	listaStaff.add(new Medico(nombre, apellido, idStaff, salario, turno, true));	
                } else if (codigo.equals("SNG")) {
                    listaGerentes.add(new Gerencia(nombre, apellido, idStaff, salario, turno, true));
                    listaStaff.add(new Gerencia(nombre, apellido, idStaff, salario, turno, true));
                } else if (codigo.equals("SSE")) {
                	listaEnfermeros.add(new Enfermero(nombre, apellido, idStaff, salario, turno, true));
                	listaStaff.add(new Enfermero(nombre, apellido, idStaff, salario, turno, true));
                }

                // Aquí puedes procesar los datos ingresados como desees
                System.out.println("\n\t\t¡Datos ingresados correctamente!");
                System.out.println("\tNombre: " + nombre);
                System.out.println("\tApellido: " + apellido);
                System.out.println("\tID del personal: " + idStaff);
                System.out.println("\tSalario: " + salario);
                System.out.println("\tTurno: " + turno);
            }else if (staffExiste && staffAlta){
            	
            	System.out.println("Este miembro del staff ya está dado de alta");
            }
            
            scanner.nextLine();
            
            System.out.println("¿Desea dar de alta de nuevo a algun miembro del staff? (S/N)");
            String repetir = scanner.nextLine();
            char primerCaracter = Character.toUpperCase(repetir.charAt(0));
            
            if(primerCaracter == 'S'){
                datosCorrectos = true;
            }else if(primerCaracter == 'N') {
                datosCorrectos = false;
            }else {
            	System.out.println("Opción inválida, por favor ingresa S o N.");
            	datosCorrectos = false;
            }
            
        } while (datosCorrectos);
        
    }

    //La función bajaPersonal solo pone el atributo "alta" a false.
    public static void bajaPersonal(ArrayList<Staff> listaStaff, ArrayList<Medico> listaMedicos, ArrayList<Enfermero> listaEnfermeros, ArrayList<Gerencia> listaGerentes) {
        boolean terminarBaja;
        Scanner scanner = new Scanner(System.in);
        
        // Realizar la baja del usuario registrado en el sistema
        do {
            System.out.println("\t╔════════════════════════════════════╗");
            System.out.println("\t║             Baja Staff             ║");
            System.out.println("\t╚════════════════════════════════════╝\n");

            System.out.println("Introduce el id del usuario a dar de baja: ");
            String idUsuario = scanner.next();
            boolean encontradoParaBaja = false;

            // Existe el usuario que se desea dar de baja?
            for (Staff staff : listaStaff) {
                if ((staff.getIdStaff().equals(idUsuario)) && (staff.isAlta())) {
                    encontradoParaBaja = true;
                    System.out.println("El usuario " + staff.getNombre() + " " + staff.getApellido() + " con ID: " +staff.getIdStaff() + " está de alta, desea darlo de baja? (S/N)");
                    char siNo = scanner.next().toUpperCase().charAt(0);

                    if (siNo == 'S') {
                        // Realizar la baja del usuario
                        for (Staff staff1 : listaStaff) {
                            if ((staff1.getIdStaff().equals(idUsuario)) && (staff1.isAlta())) {
                                staff1.setAlta(false);
                                System.out.println("Se ha dado de baja el usuario " + staff1.getIdStaff() + "\n");
                            }
                        }
                    } else if (siNo == 'N') {
                        System.out.println("Se ha cancelado la operación de dar de alta a un usuario");
                    }
                }
            }

            // Si no se encontró ningún usuario para dar de baja, imprimir un mensaje
            if (!encontradoParaBaja) {
                System.out.println("No se encontró ningún usuario con el ID proporcionado que esté de alta en el sistema.\n");
            }

            scanner.nextLine();
            System.out.println("¿Desea dar de baja de nuevo a algun paciente? (S/N)");
            String repetir = scanner.nextLine();
            char primerCaracter = Character.toUpperCase(repetir.charAt(0));

            if (primerCaracter == 'S') {
                terminarBaja = true;
            } else if (primerCaracter == 'N') {
                terminarBaja = false;
            } else {
                System.out.println("Opción inválida, por favor ingresa S o N.");
                terminarBaja = false;
            }
        } while (terminarBaja); // fin del do-while para terminar la operación bajaPersonal.
    }// cierre del método bajaPersonal.


    //La función altaAlumno crea un nuevo alumno.
    public static void altaAlumno(ArrayList<Alumno> listaAlumnos, ArrayList<Staff> listaStaff, ArrayList<AlumnoEnf> listaAlumnosEnf, ArrayList<AlumnoMedic> listaAlumnosMed, ArrayList<Medico> listaMedicos, ArrayList<Enfermero> listaEnfermeros, ArrayList<UnidadFormacion> listaUnidadFormacion, ArrayList<Cita> listaCitas) {

        // Asignar una unidad a los alumnos.
        // Asignar un miembro del personal médico.
        // Asignar cita de mañana o tarde con un miembro médico.

        Scanner scanner = new Scanner(System.in);
        char charCitaoUnidad;
        boolean datosCorrectos = false;
        
        
        
        do {
        	scanner.nextLine();
        	
        	//Variables que necesitan ser reinicializadas.
            UnidadFormacion uformacion = null;
            boolean idValido = false;
            boolean existeTutor = false;
            boolean existeAlumno = false;
            String universidad = "";
        	
        	System.out.println("Lista de alumnos dados de alta:\n");
        	for(Alumno alumno: listaAlumnos) {
        	    String idAlumno2 = alumno.getIdAlumno();
        	        System.out.println("ID del alumno: " + idAlumno2);
        	}
        	
        	
            //INTRODUCCIÓN DE DATOS
            System.out.println("\n\t╔════════════════════════════════════╗");
            System.out.println("\t║            Alta Alumnos            ║");
            System.out.println("\t╚════════════════════════════════════╝\n");

            System.out.println("Introduce el nombre:");
            String nombre = scanner.nextLine();

            System.out.println("Introduce el apellido:");
            String apellido = scanner.nextLine();

            // Validar nombre y apellido
            if (!nombre.matches("[a-zA-Z]+") || !apellido.matches("[a-zA-Z]+")) {
                System.out.println("ERROR: El nombre y el apellido no pueden contener números ni caracteres especiales. Por favor, inténtalo de nuevo.");
                scanner.nextLine(); // Limpiar el buffer del scanner
                continue;
            }

            System.out.println("Introduce el curso (Número entero entre 1-4):");
            int curso = scanner.nextInt();
            scanner.nextLine();

            if (!(curso >= 1 && curso <= 4)) {
                System.out.println("ERROR: El curso introducido no está entre 1 y 4 o no es un número entero.");
                continue;
            }


            System.out.println("Introduce el ID del alumno (debe empezar con uno de los prefijos AEO o AMO y luego seguido de hasta 3 números):");
            String idAlumno = scanner.nextLine();

          
            System.out.println("Introduce el ID del tutor (debe empezar con uno de los prefijos SSE o SSM y luego seguido de hasta 3 números):");
            System.out.println("Un Alumno de medicina debe ser alumno de un médico y viceversa");
            String idTutor = scanner.nextLine();

            //COMPROBACION DE UN ENFERMERO TIENE ALUMNO AEO Y VICEVERSA
            if (idAlumno.startsWith("AEO")) {
                // Verificar si el ID del tutor comienza con "SSE"
                if (!idTutor.startsWith("SSE")) {
                    System.out.println("ERROR: El ID del tutor debe comenzar con SSE para un alumno AEO.");
                    continue;
                }
            }
            // Verificar si el ID del alumno comienza con "AMO"
            else if (idAlumno.startsWith("AMO")) {
                // Verificar si el ID del tutor comienza con "SSM"
                if (!idTutor.startsWith("SSM")) {
                    System.out.println("ERROR: El ID del tutor debe comenzar con SSM para un alumno AMO.");
                    continue;
                }
            }
            // En caso de que el ID del alumno no comience con ninguno de los prefijos esperados
            else {
                System.out.println("ERROR: El ID del alumno debe comenzar con AEO o AMO.");
                continue;
            }
            
            
            //COMPROBACIÓN DE QUE EL MÉDICO O EL ENFERMERO EXISTE
            for(Staff staff : listaStaff) {
                if (staff.getIdStaff().equals(idTutor)) {
                    existeTutor = true;
                }
            }

            for(Alumno alumno : listaAlumnos) {
                if (alumno.getIdAlumno().equals(idAlumno)) {
                    System.out.println(idAlumno + " existe" );
                    existeAlumno = true;
                }
            }
            
            System.out.println(existeTutor);
            System.out.println(existeAlumno);
            
            //Si no existe el tutor no sigo con el programa.
            if(existeTutor && !existeAlumno) {
            //System.out.println("¿Existe el tutor? " + existeTutor);
	            System.out.println("¿Deseas que el alumno sea enviado a una cita (C) o que sea asignado a una Unidad de Formación (U)?\n");
	            charCitaoUnidad = scanner.next().toUpperCase().charAt(0);
	
	            
	            
	            if (charCitaoUnidad == 'U') {    //Seleccionamos que queremos que el alumno se vaya a una unidad de formación.
	
		            System.out.println("Introduce el turno (1: Mañana, 2: Tarde, 3: Noche):");
		            int turno = scanner.nextInt();
		
		            // Validar turno
		            if (turno < 1 || turno > 3) {
		                System.out.println("El turno debe ser 1 (mañana), 2 (tarde) o 3 (noche). Por favor, inténtalo de nuevo.");
		                scanner.nextLine(); // Limpiar el buffer del scanner
		                continue;
		            }
		
		
		            System.out.println("Introduce el nombre de la universidad:");
		            universidad = scanner.next();
		
		            //Imprimir lista
		            System.out.println("Lista de Unidades de Formación:");
		            for (int i = 0; i < listaUnidadFormacion.size(); i++) {
		                System.out.println((i + 1) + ". " + listaUnidadFormacion.get(i).getNombre()); // Suponiendo que la clase UnidadFormacion tiene un método getNombre() que devuelve el nombre de la unidad
		            }
		
		            // Solicitar al usuario que elija una unidad de formación
		            System.out.println("Seleccione una Unidad de Formación ingresando su número:");
		            int opcionSeleccionada = scanner.nextInt();
		
		            // Validar la entrada del usuario
		            if (opcionSeleccionada < 1 || opcionSeleccionada > listaUnidadFormacion.size()) {
		                System.out.println("¡Opción inválida! Por favor, seleccione un número válido.");
		            } else {
		                // Obtener el objeto UnidadFormacion seleccionado por el usuario
		                uformacion = listaUnidadFormacion.get(opcionSeleccionada - 1);
		                	if(idAlumno.startsWith("AMO")) {
		                		listaAlumnosMed.add(new AlumnoMedic(nombre, apellido, curso, idAlumno, idTutor, universidad, uformacion));            // Por ejemplo, puedes asignar el campo de alta como true por defecto
			                    listaAlumnos.add(new AlumnoMedic(nombre, apellido, curso, idAlumno, idTutor, universidad, uformacion));
		                	}else if(idAlumno.startsWith("AEO")) {
			                    listaAlumnosEnf.add(new AlumnoEnf(nombre, apellido, curso, idAlumno, idTutor, universidad, uformacion));            // Por ejemplo, puedes asignar el campo de alta como true por defecto
			                    listaAlumnos.add(new AlumnoEnf(nombre, apellido, curso, idAlumno, idTutor, universidad, uformacion));

			                    datosCorrectos = true;
		                	}

		                System.out.println("Alumno añadido correctamente.");
		            }
		
		            // Si llegamos aquí, todos los datos son válidos
		
		            // Aquí puedes procesar los datos ingresados como desees
		            System.out.println("\n\t\t¡Datos ingresados correctamente!");
		            System.out.println("\tNombre: " + nombre);
		            System.out.println("\tApellido: " + apellido);
		            System.out.println("\tCurso: " + curso);
		            System.out.println("\tID del Alumno: " + idAlumno);
		            System.out.println("\tID del Tutor: " + idTutor);
		            System.out.println("\tUniversidad: " + universidad);
		            System.out.println("Ha seleccionado: " + uformacion.getNombre());
		
		            //                 System.out.println("Mostrando el array completo de alumnos");
		            //                 for(Alumno alumno : listaAlumnos){
		            //                     System.out.println("nombre: " + alumno.getNombre() + " id: " + alumno.getIdAlumno());
		            //                 }
	
	            } else if (charCitaoUnidad == 'C') {    //Seleccionamos que el Alumno se vaya a una cita con el Médico.
	
	                boolean medicoEncontrado = false;
	                boolean enfermeroEncontrado = false;
	                
	                if (idTutor.startsWith("SSM")) {        //Si la cita es con un médico
	                	datosCorrectos = true;
	                	boolean citasEncontradas = false; // Variable para verificar si se encontraron citas para el enfermero
	                	int index = 1;
	                	for (Medico medico : listaMedicos) {
	                	    if (medico.getIdStaff().equals(idTutor)) { // Si está el médico
	                	        medicoEncontrado = true;
	                	        
	                	        // Mostrar las citas asociadas a ese médico con un número de índice
	                	        System.out.println("Citas del médico " + medico.getNombre() + " " + medico.getApellido() + ":");
	                	        


	                	        for (Cita cita : listaCitas) {
	                	            if (cita.getIdEspecialista().equals(idTutor)) {
	                	                System.out.println(index + ". " + cita); // Suponiendo que tienes un método toString() en la clase Cita para mostrar la información de la cita
	                	                index++;
	                	                citasEncontradas = true; // Se encontraron citas para el enfermero
	                	            }
	                	        }
	                	    }
	                	}
	                	
            	        if(citasEncontradas) {
                	        // Permitir al usuario seleccionar una cita
                	        System.out.println("Seleccione el número de la cita:");
                	        int numeroCita = scanner.nextInt();

                	        // Validar la entrada del usuario
                	        if (numeroCita < 1 || numeroCita > index - 1) {
                	            System.out.println("Número de cita no válido.");
                	        } else {
                	            // Obtener la cita seleccionada
                	            Cita citaSeleccionada = null;
                	            index = 1;
                	            for (Cita cita : listaCitas) {
                	                if (cita.getIdEspecialista().equals(idTutor)) {
                	                    if (index == numeroCita) {
                	                        citaSeleccionada = cita;
                	                        listaCitas.remove(cita); // Eliminar la cita seleccionada (para evitar la duplicidad)
                	                        break;
                	                    }
                	                    index++;
                	                }
                	            }

                	            if ((medicoEncontrado) && (datosCorrectos)) {
                	                // Crear una nueva instancia de Cita con todos los datos intactos y el ID del alumno
        		                	if(idAlumno.startsWith("AMO")) {
        			                    listaAlumnosMed.add(new AlumnoMedic(nombre, apellido, curso, idAlumno, idTutor, "", null));            // Por ejemplo, puedes asignar el campo de alta como true por defecto
        			                    listaAlumnos.add(new AlumnoMedic(nombre, apellido, curso, idAlumno, idTutor, "", null));
        		                	}else if(idAlumno.startsWith("AEO")) {
        			                    listaAlumnosEnf.add(new AlumnoEnf(nombre, apellido, curso, idAlumno, idTutor, "", null));            // Por ejemplo, puedes asignar el campo de alta como true por defecto
        			                    listaAlumnos.add(new AlumnoEnf(nombre, apellido, curso, idAlumno, idTutor, "", null));
        			                    datosCorrectos = true;
        		                	}
                	                listaCitas.add(new Cita(citaSeleccionada.getDiaCita(), citaSeleccionada.getMesCita(), citaSeleccionada.getAnnoCita(), citaSeleccionada.getIdEspecialista(), citaSeleccionada.getIdPaciente(), citaSeleccionada.getCita(), true, idAlumno, citaSeleccionada.getTurnoCita()));
                	                System.out.println("Cita agregada con éxito para el alumno con ID: " + idAlumno);

                	                listaAlumnosEnf.add(new AlumnoEnf(nombre, apellido, curso, idAlumno, idTutor, "", null));
                	                System.out.println("\n\t\t¡Datos ingresados correctamente!");
                	                System.out.println("\tNombre: " + nombre);
                	                System.out.println("\tApellido: " + apellido);
                	                System.out.println("\tCurso: " + curso);
                	                System.out.println("\tID del Alumno: " + idAlumno);
                	                System.out.println("\tID del Tutor: " + idTutor);
                	            } else {
                	                System.out.println("Los datos son incorrectos.");
                	            }

                	        }
            	        }else {
            	        	System.out.println("Este médico no tiene citas.\n");
            	        }
	                }//Fin del if para si la cita es con un medico
	                
	                
	                if (idTutor.startsWith("SSE")) { // Si la cita es con un enfermero
	                    datosCorrectos = true;
	                    boolean citasEncontradas = false; // Variable para verificar si se encontraron citas para el enfermero
	                    int index = 1;
	                    for (Enfermero enfermero : listaEnfermeros) {
	                        if (enfermero.getIdStaff().equals(idTutor)) { // Si está el enfermero
	                            enfermeroEncontrado = true;
	                            System.out.println("Citas del enfermero " + enfermero.getNombre() + " " + enfermero.getApellido() + ":");

	                            
	                            for (Cita cita : listaCitas) {
	                                if (cita.getIdEspecialista().equals(idTutor)) {
	                                    System.out.println(index + ". " + cita); // Suponiendo que tienes un método toString() en la clase Cita para mostrar la información de la cita
	                                    index++;
	                                    citasEncontradas = true; // Se encontraron citas para el enfermero
	                                }
	                            }
	                        }
	                    }

	                    if (citasEncontradas) {
	                        // Permitir al usuario seleccionar una cita
	                        System.out.println("Seleccione el número de la cita:");
	                        int numeroCita = scanner.nextInt();

	                        // Validar la entrada del usuario
	                        if (numeroCita < 1 || numeroCita > index - 1) {
	                            System.out.println("Número de cita no válido.");
	                        } else {
	                            // Obtener la cita seleccionada
	                            Cita citaSeleccionada = null;
	                            index = 1;
	                            for (Cita cita : listaCitas) {
	                                if (cita.getIdEspecialista().equals(idTutor)) {
	                                    if (index == numeroCita) {
	                                        citaSeleccionada = cita;
	                                        listaCitas.remove(cita); // Eliminar la cita seleccionada (para evitar la duplicidad)
	                                        break;
	                                    }
	                                    index++;
	                                }
	                            }

	                            if (citaSeleccionada != null) {
	                                // Procesar la cita seleccionada y los datos del estudiante
	                                if ((enfermeroEncontrado) && (datosCorrectos)) {
	                                    // Crear una nueva instancia de Cita con todos los datos intactos y el ID del alumno
	                                    if(idAlumno.startsWith("AMO")) {
	                                        listaAlumnosMed.add(new AlumnoMedic(nombre, apellido, curso, idAlumno, idTutor, "", null));            // Por ejemplo, puedes asignar el campo de alta como true por defecto
	                                        listaAlumnos.add(new AlumnoMedic(nombre, apellido, curso, idAlumno, idTutor, "", null));
	                                    } else if(idAlumno.startsWith("AEO")) {
	                                        listaAlumnosEnf.add(new AlumnoEnf(nombre, apellido, curso, idAlumno, idTutor, "", null));            // Por ejemplo, puedes asignar el campo de alta como true por defecto
	                                        listaAlumnos.add(new AlumnoEnf(nombre, apellido, curso, idAlumno, idTutor, "", null));
	                                        datosCorrectos = true;
	                                    }
	                                    listaCitas.add(new Cita(citaSeleccionada.getDiaCita(), citaSeleccionada.getMesCita(), citaSeleccionada.getAnnoCita(), citaSeleccionada.getIdEspecialista(), citaSeleccionada.getIdPaciente(), citaSeleccionada.getCita(), true, idAlumno, citaSeleccionada.getTurnoCita()));
	                                    System.out.println("Cita agregada con éxito para el alumno con ID: " + idAlumno);

	                                    listaAlumnosEnf.add(new AlumnoEnf(nombre, apellido, curso, idAlumno, idTutor, "", null));
	                                    System.out.println("\n\t\t¡Datos ingresados correctamente!");
	                                    System.out.println("\tNombre: " + nombre);
	                                    System.out.println("\tApellido: " + apellido);
	                                    System.out.println("\tCurso: " + curso);
	                                    System.out.println("\tID del Alumno: " + idAlumno);
	                                    System.out.println("\tID del Tutor: " + idTutor);
	                                } else {
	                                    System.out.println("Los datos son incorrectos.");
	                                }
	                            } else {
	                                System.out.println("Error: no se pudo encontrar la cita seleccionada.");
	                            }
	                        }
	                    } else {
	                        System.out.println("Este enfermero no tiene citas.\n");
	                    }
	                }
	            }//Fin de la opción para dar de alta a alumno por citas
	            
            }else{
            	System.out.println("ERROR: El tutor seleccionado no existe o el alumno ya está dado de alta");
            	System.out.println("Voy a listar los Médicos, Enfermeros y Alumnos para que compruebes los que están o no registrados.\n");
            	for(Staff staff: listaStaff) {
            	    String idStaff = staff.getIdStaff();
            	    if(idStaff.startsWith("SSM") || idStaff.startsWith("SSE")) {
            	        System.out.println("ID del staff: " + idStaff);
            	    }
            	}
            	System.out.println("");

            	for(Alumno alumno: listaAlumnos) {
            	    String idAlumno2 = alumno.getIdAlumno();
            	    if(idAlumno2.startsWith("AEO") || idAlumno2.startsWith("AMO")) {
            	        System.out.println("ID del alumno: " + idAlumno2);
            	    }
            	}
            	
            }//Si no hay tutor no sigo con el programa, fin del if (existeTutor)

            // Preguntar al usuario si desea realizar otra operación
            System.out.println("¿Desea dar de alta a un nuevo Alumno? (S/N):");
            char opcion = scanner.next().charAt(0);
            if (opcion == 's' || opcion == 'S') {
                datosCorrectos = false; // Poner datosCorrectos a false si se desea repetir la operación
            } else if (opcion == 'n' || opcion == 'N') {
                datosCorrectos = true; // Poner datosCorrectos a true para salir del bucle
            }

            scanner.nextLine();//limpiar el buffer para evitar problemas en la impresión del menú de nuevo
            
        } while (!datosCorrectos);
    }

    
    public static void busquedaEmpleados(ArrayList<Staff> listaStaff){
    	boolean buscarOtro = true;
        Scanner scanner = new Scanner(System.in);
        boolean empleadoEncontrado = false;
        
        do {
	        System.out.println("Realizar búsqueda de Empleados del sistema");
	        System.out.println("¿Desea buscar por nombre (1) o por ID (2)?");
	        int opcion = scanner.nextInt();
	        scanner.nextLine(); // Limpiar el buffer
	        
	        if (opcion == 1) {
	            System.out.println("Introduce el nombre:");
	            String nombre = scanner.nextLine();
	            
	            for (Staff staff : listaStaff) {
	            	if (staff.getNombre().equalsIgnoreCase(nombre)) {
	            	    System.out.println("\nEmpleado encontrado:");
	            	    System.out.print("Nombre: " + staff.getNombre() + "\n");
	            	    System.out.print("Apellido: " + staff.getApellido() + "\n");
	            	    System.out.print("Id del Empleado: " + staff.getIdStaff() + "\n");
	            	    System.out.print("Salario: " + staff.getSalario() + "\n");
	            	    System.out.print("Turno: " + staff.getTurno() + "\n");
	            	    System.out.print("Alta: " + staff.isAlta() + "\n\n");
	            	    empleadoEncontrado = true;
	            	}
	            }
	            
	            if (!empleadoEncontrado) {
	                System.out.println("No se encontró ningún empleado con ese nombre.");
	            }
	            
	            buscarOtro = preguntarBuscarOtro(scanner);
	        } else if (opcion == 2) {
	            System.out.println("Introduce la ID:");
	            String id = scanner.nextLine();
	            
	            for (Staff staff : listaStaff) {
	                if (staff.getIdStaff().equalsIgnoreCase(id)) {
	                    System.out.println("Empleado encontrado:");
	                    System.out.print("Nombre: " + staff.getNombre() + "\n");
	                    System.out.print("Apellido: " + staff.getApellido() + "\n");
	                    System.out.print("Id del Empleado: " + staff.getIdStaff() + "\n");
	                    System.out.print("Salario: " + staff.getSalario() + "\n");
	                    System.out.print("Turno: ");
	                    switch (staff.getTurno()) {
	                        case 1:
	                            System.out.println("Mañana");
	                            break;
	                        case 2:
	                            System.out.println("Tarde");
	                            break;
	                        case 3:
	                            System.out.println("Noche");
	                            break;
	                        default:
	                            System.out.println("Turno desconocido");
	                    }
	                    System.out.print("Alta: " + staff.isAlta() + "\n\n");
	                    return;
	                }
	            }
	            System.out.println("No se encontró ningún empleado con esa ID.");
	        } else {
	            System.out.println("Opción inválida.");
	        }
        } while (buscarOtro);
    }

    
	public static boolean preguntarBuscarOtro(Scanner scanner) {
	    System.out.println("¿Desea buscar otro empleado? (S/N)");
	    String respuesta = scanner.nextLine().toUpperCase();
	    return respuesta.equals("S");
	}

    
}//cierre de la clase Gerencia.