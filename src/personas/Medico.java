package personas;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;
import unidades.Habitacion;
import unidades.Hospitalizacion;
import unidades.UnidadFormacion;

public class Medico extends Sanitario{

    //Atributos de médico
    
    public Medico(String nombre, String apellido, String idStaff, double salario, int turno, boolean alta){    
        super(nombre, apellido, idStaff, salario, turno, alta);
    }
    
    //La función altaAlumno crea un nuevo alumno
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

    
    //La función altaPaciente crea un nuevo paciente?
    public static void altaPaciente(ArrayList<Paciente> listaPacientes, ArrayList<Medico> listaMedicos) {
        boolean datosCorrectos;
        boolean idValido = false;
        String nombre;
        String apellido;
        int edad = 0;
        String historialClinico = "";
        String diagnostico = "";
        String tratamiento = "";
        boolean seguro = false;
        boolean ingresado = false;
        String idPaciente;
        String repetir;
        boolean altaP = false;
        
        Scanner scanner = new Scanner(System.in);
        
        do {
        	datosCorrectos = true;
        	
            // INTRODUCCIÓN DE DATOS
        	System.out.println("\t╔════════════════════════════════════╗");
        	System.out.println("\t║           Alta Pacientes           ║");
        	System.out.println("\t╚════════════════════════════════════╝");

            System.out.println("Introduce el nombre:");
            nombre = scanner.nextLine();

            System.out.println("Introduce el apellido:");
            apellido = scanner.nextLine();

            // Validar nombre y apellido
            if (!nombre.matches("[a-zA-Z]+") || !apellido.matches("[a-zA-Z]+")) {
                System.out.println("El nombre y el apellido no pueden contener números ni caracteres especiales. Por favor, inténtalo de nuevo.");
                scanner.nextLine(); // Limpiar el buffer del scanner
                continue;
            }

            System.out.println("Introduce la edad:");
            edad = scanner.nextInt();
            scanner.nextLine(); // Limpiar el buffer del scanner

            
            System.out.println("Introduce el diagnóstico:");
            diagnostico = scanner.nextLine();

            System.out.println("Introduce el tratamiento:");
            tratamiento = scanner.nextLine();

            System.out.println("¿Tiene seguro médico? (true/false):");
            seguro = scanner.nextBoolean();
            scanner.nextLine(); // Limpiar el buffer del scanner
            
            System.out.println("¿Está ingresado? (true/false):");
            ingresado = scanner.nextBoolean();
            scanner.nextLine(); // Limpiar el buffer del scanner

            System.out.println("Introduzca el id del médico que se asignará a este paciente");
            System.out.println("(SSM123 Puede ser usted mismo u otro compañero)");
            String idMedico = scanner.nextLine();
            
            //Bucle para recorrer el array de medicos
            for(Medico medico : listaMedicos){
                if(medico.getIdStaff().equals(idMedico)){
                    // Si llegamos aquí, todos los datos son válidos
                    idMedico = medico.getIdStaff();
                    // Crear instancia de Paciente y agregarla a la lista
                }
            }
            
            
            System.out.println("\n\nLista de pacientes:");
            for(Paciente paciente : listaPacientes) {
            	System.out.println("Id del paciente: " + paciente.getIdPaciente() + "\nNombre del paciente: "  + paciente.getNombre() + "\nAlta: "+ paciente.isAlta() +"\n");
            }
            
            System.out.println("Introduzca el id del paciente (Uno que no se encuentre registrado)");
            idPaciente = scanner.nextLine();
            
            boolean altaPaciente = false;
            
            //Bucle para recorrer el array de medicos
            for(Paciente paciente: listaPacientes){
                if(paciente.getIdPaciente().equals(idPaciente) && !paciente.isAlta()){
                    //si el paciente ya está registrado en el sistema se le dará de alta.
                    System.out.println("El paciente con id " + paciente.getIdPaciente() + " ya está registrado en el sistema, se procederá a darlo de alta.\n");
                    paciente.setAlta(true);
                    datosCorrectos = false;             // Establecer a false si el paciente ya está registrado.
                    break; // Salir del bucle actual.
                }else if (paciente.getIdPaciente().equals(idPaciente) && paciente.isAlta()){
                	altaPaciente = true;			//Si el paciente 
                	datosCorrectos = false;

                }//Fin del if
            }//Fin del bucle
            
            //System.out.println("Datos correctos es: " + datosCorrectos);
            
            if(datosCorrectos) {
                altaP = true;
                System.out.println("El paciente no está dado de alta en el sistema, se procederá a crear .\n");
                listaPacientes.add(new Paciente(nombre, apellido, edad, historialClinico, diagnostico, tratamiento, seguro, ingresado, idMedico, idPaciente, altaP));

                // Mostrar los datos ingresados
                System.out.println("\n\t\t¡Datos ingresados correctamente!");
                System.out.println("\tNombre: " + nombre);
                System.out.println("\tApellido: " + apellido);
                System.out.println("\tEdad: " + edad);
                System.out.println("\tHistorial Clínico: " + historialClinico);
                System.out.println("\tDiagnóstico: " + diagnostico);
                System.out.println("\tTratamiento: " + tratamiento);
                System.out.println("\tSeguro Médico: " + seguro);
                System.out.println("\tIngresado: " + ingresado);
                System.out.println("Paciente dado de alta exitosamente.");
            }
            
            
            if(altaPaciente) {
            	System.out.println("Este paciente ya está dado de alta.\n");
            }
            
            scanner.nextLine();//Limpiar el buffer
            
            System.out.println("¿Desea dar de alta de nuevo a algun paciente? (S/N)");
            repetir = scanner.nextLine();
            char primerCaracter = Character.toUpperCase(repetir.charAt(0));
            
            if (primerCaracter == 'S') {
                datosCorrectos = true;
            } else if (primerCaracter == 'N') {
                datosCorrectos = false;
            } else {
                System.out.println("Opción inválida, por favor ingresa S o N.");
                datosCorrectos = false;
            }
            
            System.out.println("Datos correctos: " + datosCorrectos);
            
        } while (datosCorrectos);
         
    }//fin de altaPaciente
    
    
    public static void citaPaciente(ArrayList<Paciente> listaPacientes, ArrayList<Medico> listaMedicos, ArrayList<Cita> listaCitas, String idMedico){


            // Obtener la fecha actual
            LocalDate currentDate = LocalDate.now();
            int diaActual = currentDate.getDayOfMonth();
            int mesActual = currentDate.getMonthValue();
            int annoActual = currentDate.getYear();
            
            int contadorCitas = 0;
            int diaCita, mesCita, annoCita, turnoCita;
            boolean citaCorrecta = false;
            String idPaciente;
            
            Scanner scanner = new Scanner(System.in);

        do {
        	System.out.println("\t╔════════════════════════════════════╗");
        	System.out.println("\t║            Cita Paciente           ║");
        	System.out.println("\t╚════════════════════════════════════╝\n");
            System.out.println("\nSu id es " + idMedico + ".");

            //Datos que se necesita para hacer funcionar el método comprobar fecha.
            System.out.println("Introduzca un día del mes para la cita (numero entero):");
            diaCita = scanner.nextInt();
            
            System.out.println("Introduzca un mes para la cita (numero entero):");
            mesCita = scanner.nextInt();
            
            System.out.println("Introduzca un año para la cita (numero entero):");
            annoCita = scanner.nextInt();
            
            //Limpiar el buffer
            scanner.nextLine();
            
            //Controlar que la fecha introducida sea posterior a la fecha actual.
            if (annoCita > annoActual || (annoCita == annoActual && mesCita > mesActual) || (annoCita == annoActual && mesCita == mesActual && diaCita > diaActual)) {
                System.out.println("\nLa fecha de la cita es posterior a la actual.");
            } else {
                System.out.println("\nLa fecha de la cita no es posterior a la fecha actual.");
                continue;
            }
            
            //Atributos de cita int diaCita, int mesCita, int annoCita, String idEspecialista, String idPaciente, int cita, boolean alumno, String idAlumno
            Cita citaTemporal = new Cita(diaCita, mesCita, annoCita, idMedico, "TEMPORAL", 9, false, "", 1);
            
            // Controlar que la fecha introducida sea posible
            int diasDelMes = citaTemporal.comprobarFecha(diaCita, mesCita, annoCita);
            if (diasDelMes == -1) {
                System.out.println("\nLa fecha introducida no es posible.");
                continue;
            }
            
            citaTemporal = null;
            
            System.out.println("Teclee el id del paciente (formato POOXX): ");
            idPaciente = scanner.nextLine();
            
            //Comprobar el id del paciente
            for(Paciente paciente: listaPacientes){
                if(paciente.getIdPaciente().equals(idPaciente)){
                    citaCorrecta = true;
                }
            }
            
			do {
			    System.out.println("¿Por la mañana (1) o por la tarde (2)? ");
			    turnoCita = scanner.nextInt();
			    
			    if(turnoCita != 1 && turnoCita != 2) {
			        System.out.println("Por favor, ingresa un valor válido (1 o 2).");
			    }
			} while (turnoCita != 1 && turnoCita != 2);
            
            
			if (citaCorrecta) {
			    // Calcular el nuevo número de cita
			    int maxCitaExistente = 0;
			    for (Cita citaExistente : listaCitas) {
			        if (citaExistente.getIdEspecialista().equals(idMedico) && citaExistente.getTurnoCita() == turnoCita) {
			            maxCitaExistente = Math.max(maxCitaExistente, citaExistente.getCita());
			        }
			    }
			    
			    int nuevoNumeroCita = maxCitaExistente + 1;

			    listaCitas.add(new Cita(diaCita, mesCita, annoCita, idMedico, idPaciente, nuevoNumeroCita, false, "", turnoCita));

			    // Imprimir el mensaje de confirmación con el nuevo número de cita
			    System.out.println("\n\t\tResumen de la cita:");
			    System.out.println("\tFecha: " + diaCita + "/" + mesCita + "/" + annoCita);
			    System.out.println("\tID Médico: " + idMedico);
			    System.out.println("\tID Paciente: " + idPaciente);
			    System.out.println("\tNúmero de cita: " + nuevoNumeroCita);
			    System.out.println("\tTurno de la cita: " + (turnoCita == 1 ? "Mañana" : "Tarde"));
			    System.out.println("Cita agendada exitosamente.");
                
            }else{
                System.out.println("El id del paciente no está registrado.");
            }
            
            System.out.println("\nCitas del especialista " + idMedico + ":");

            for (Cita cita : listaCitas) {
                if (cita.getIdEspecialista().equals(idMedico)) {
                    System.out.println(cita.toString());
                }
            }
            
            
            scanner.nextLine();
            System.out.println("¿Desea dar una nueva cita? (S/N)");
            String repetir = scanner.nextLine();
            char primerCaracter = Character.toUpperCase(repetir.charAt(0));

            if (primerCaracter == 'S') {
            	citaCorrecta = true;
            } else if (primerCaracter == 'N') {
            	citaCorrecta = false;
            } else {
                System.out.println("Opción inválida, por favor ingresa S o N.");
                citaCorrecta = false;
            }
            
        }while(citaCorrecta);
    }

    
    public static void actualizarExpediente(ArrayList<Paciente> listaPacientes){
        
        Scanner scanner = new Scanner(System.in);
        String idPaciente = "";
        boolean pacienteExiste = false;
        boolean datosCorrectos = false;
        
        do {
	    	System.out.println("\t╔════════════════════════════════════╗");
	    	System.out.println("\t║       Actualizar Expediente        ║");
	    	System.out.println("\t╚════════════════════════════════════╝\n");
	        
	    	
	    	//Lista de pacientes de alta pero no ingresados
	    	System.out.println("Lista de pacientes de alta pero no ingresados\n");
	        for(Paciente paciente: listaPacientes){
	        	 if(paciente.isAlta() && !paciente.isIngresado()){
	        		 System.out.println(paciente.toString() + "\n");
	        	 }
	        }
	    	
	        //Introduce el 
	        System.out.println("Introduzca el id del paciente (POOXX)");
	        idPaciente = scanner.nextLine().toUpperCase();
	        
        	//Bucle para recorrer el array de medicos
	        for(Paciente paciente: listaPacientes){
	        	
	            if(paciente.getIdPaciente().equals(idPaciente) && paciente.isAlta() && !paciente.getDiagnostico().equals("") && !paciente.getTratamiento().equals("")){
	                System.out.println("El paciente con id " + idPaciente + " se encuentra registrado en el programa. \n");
	                String historialExistente = paciente.getHistorialClinico();
	                String nuevoDiagnostico = paciente.getDiagnostico();
	                String nuevoTratamiento = paciente.getTratamiento();
	                
	                // Concatenar el nuevo diagnóstico y tratamiento con el historial existente
	                String historialActualizado = historialExistente + "\n\nDiagnóstico: " + nuevoDiagnostico + "\nTratamiento: " + nuevoTratamiento + "\n";
	                
	                paciente.setDiagnostico("");                         //Borramos el Diagnóstico del paciente
	                paciente.setTratamiento("");
	                
	                // Actualizar el campo historialMedico del paciente
	                paciente.setHistorialClinico(historialActualizado);
	                paciente.setAlta(false); 	//Se da de baja al paciente hasta que se le vuelva a dar de alta y dar un nuevo diagnóstico o tratamiento
	                System.out.println("Mostrando el expediente del Paciente: " + idPaciente + ".\n");
	                System.out.println(paciente.getHistorialClinico());
	                break; // Salir del bucle actual.

	            }
	        }
	        
	        System.out.println("¿Desea actualizar el expediente de algun paciente más? (S/N)");
	        String repetir = scanner.nextLine();
	        char primerCaracter = Character.toUpperCase(repetir.charAt(0));

	        
	        
            if (primerCaracter == 'S') {
                datosCorrectos = true;
            } else if (primerCaracter == 'N') {
                datosCorrectos = false;
            } else {
                System.out.println("Opción inválida, por favor ingresa S o N.");
                datosCorrectos = false;
            }
            
        }while(datosCorrectos);
    }

    
    public static void consultaCalendarioStaff( ArrayList<Cita> listaCitas, String idMedico){
        
        Scanner scanner = new Scanner(System.in);
        
        //El calendario del médico iniciado en el sistema se mostrará a continuación.\
    	System.out.println("\t╔════════════════════════════════════╗");
    	System.out.println("\t║          Calendario Staff          ║");
    	System.out.println("\t╚════════════════════════════════════╝\n");
        
        
        for(Cita cita: listaCitas) {
            if (cita.getIdEspecialista().equals(idMedico)) {
                System.out.println("Cita encontrada:");
                System.out.println("Día: " + cita.getDiaCita());
                System.out.println("Mes: " + cita.getMesCita());
                System.out.println("Año: " + cita.getAnnoCita());
                System.out.println("ID del Especialista: " + cita.getIdEspecialista());
                System.out.println("ID del Paciente: " + cita.getIdPaciente());
                System.out.println("Número de cita: " + cita.getCita() + "\n");
            }
        }
    }


    public static void altaIngresados(ArrayList<Paciente> listaPacientes, Habitacion[] listaHabitaciones) {
        Scanner scanner = new Scanner(System.in);
        String idPaciente = "";
        boolean datosCorrectos = false;
        int numeroHabitacionAsignada = 0;
        String repetir;
        
        do {
        
	    	System.out.println("\t╔════════════════════════════════════╗");
	    	System.out.println("\t║           Alta Ingresados          ║");
	    	System.out.println("\t╚════════════════════════════════════╝\n");
	        
	        
	
	        System.out.println("Lista de pacientes de alta que no están ingresados");
	        for (Paciente paciente : listaPacientes) {
	            if (!paciente.isIngresado() && paciente.isAlta()) {
	                System.out.println(paciente.getNombre() + " " + paciente.getIdPaciente() + " Ingresado: " + paciente.isIngresado() + " Dado de alta: " + paciente.isAlta());
	            }
	        }
	
	        //Introduce el id del paciente.
	        System.out.println("Teclee el id del paciente (formato POOXX): ");
	        idPaciente = scanner.nextLine();
	
	        for (Paciente paciente : listaPacientes) {
	            if (paciente.getIdPaciente().equalsIgnoreCase(idPaciente) && !paciente.isIngresado() && paciente.isAlta()) {
	                datosCorrectos = true;
	                paciente.setIngresado(true);
	            }
	        }
	
	        if (!datosCorrectos) {
	            System.out.println("El paciente no existe o no está ingresado.");
	        } else {
	            System.out.println("El paciente ha sido dado de baja correctamente.");
	        }
	
	        System.out.println("\nLista de pacientes ingresados");
	        for (Paciente paciente : listaPacientes) {
	            if (paciente.isIngresado()) {
	                System.out.println(paciente.getNombre() + " " + paciente.getIdPaciente() + " Ingresado: " + paciente.isIngresado() + " Dado de alta: " + paciente.isAlta());
	            }
	        }
	
	        System.out.println("\n");
	
	        // Encuentra una habitación disponible y asigna al paciente
	        for (Habitacion habitacion : Hospitalizacion.getListaHabitaciones()) {
	            if (habitacion.isDisponible() && habitacion.getIdPaciente().equals("") && datosCorrectos) {
	                habitacion.setDisponible(false);
	                habitacion.setIdPaciente(idPaciente);
	                System.out.println("Habitación número: "  + habitacion.getNumero() + " asignada al paciente con id: " + habitacion.getIdPaciente());
	                break;
	            }
	        }
	        
	        System.out.println("¿Desea dar de alta de nuevo a algun paciente? (S/N)");
	        repetir = scanner.nextLine();
	        char primerCaracter = Character.toUpperCase(repetir.charAt(0));
	        
	        if(primerCaracter == 'S'){
	            datosCorrectos = true;
	        }else if(primerCaracter == 'N') {
	            datosCorrectos = false;
	        }else {
	        	System.out.println("Opción inválida, por favor ingresa S o N.");
	        	datosCorrectos = false;
	        }
        }while(datosCorrectos); 
    }


    public static void bajaIngresados(ArrayList<Paciente> listaPacientes, Habitacion[] listaHabitaciones) {
        
        Scanner scanner = new Scanner(System.in);
        boolean datosCorrectos = false;
        String idPaciente;
        int index = 0;
        
        do {
            
            //Mostrar lista pacientes ingresados
        	System.out.println("\t╔════════════════════════════════════╗");
        	System.out.println("\t║           Baja Ingresados          ║");
        	System.out.println("\t╚════════════════════════════════════╝\n");

            for (Iterator<Paciente> iterator = listaPacientes.iterator(); iterator.hasNext();) {
                Paciente paciente = iterator.next();
                if (paciente.isAlta() && paciente.isIngresado()) {
                    System.out.println(paciente.toString() + "\n");
                    index++;
                }
            }

	        if(index != 0) {
	            //Introduce el id del paciente.
	            System.out.println("Teclee el id del paciente que quiere dar de baja (formato POOXX): ");
	            idPaciente = scanner.nextLine();
	            
	            for (Iterator<Paciente> iterator = listaPacientes.iterator(); iterator.hasNext();) {
	                Paciente paciente = iterator.next();
	                if (paciente.isAlta() && paciente.isIngresado() && paciente.getIdPaciente().equals(idPaciente)) {
	                    iterator.remove(); // Eliminar el paciente de la lista
	                    System.out.println("Se ha dado de baja al paciente: " + idPaciente + "\n");
	                    break;
	                }
	            }
	        } else {
	        	System.out.println("No hay pacientes ingresados para dar de baja\n");
	        }
	         
	        System.out.println("¿Desea dar de alta de nuevo a algun paciente? (S/N)");
	        String repetir = scanner.nextLine();
	        char primerCaracter = Character.toUpperCase(repetir.charAt(0));

	        
            if (primerCaracter == 'S') {
                datosCorrectos = true;
                index = 0;
            } else if (primerCaracter == 'N') {
                datosCorrectos = false;
            } else {
                System.out.println("Opción inválida, por favor ingresa S o N.");
                datosCorrectos = false;
            }
            
            
        } while (datosCorrectos);
    }
}
