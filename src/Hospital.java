import unidades.*;
import personas.*;
import java.util.Scanner;
import java.lang.reflect.Array;
import java.util.ArrayList; // Importar ArrayList


public class Hospital{
       
	static ArrayList<Enfermero> listaEnfermeros = new ArrayList<Enfermero>();	//Hacer un ArrayList de los enfermeros del hospital.
	static ArrayList<Medico> listaMedicos = new ArrayList<Medico>();
	static ArrayList<Gerencia> listaGerentes = new ArrayList<Gerencia>();
	static ArrayList<Staff> listaStaff = new ArrayList<Staff>();

	static ArrayList<AlumnoEnf> listaAlumnosEnf = new ArrayList<AlumnoEnf>();
	static ArrayList<AlumnoMedic> listaAlumnosMed = new ArrayList<AlumnoMedic>();
	static ArrayList<Alumno> listaAlumnos = new ArrayList<Alumno>();
	
	static ArrayList<UnidadFormacion> listaUformacion = new ArrayList<UnidadFormacion>();
	static ArrayList<Paciente> listaPacientes = new ArrayList<Paciente>();
	
	static ArrayList<Cita> listaCitas = new ArrayList<Cita>();
	
	static Habitacion[] listaHabitaciones = new Habitacion[90];


    public static void main(String[] args){
    	
        Iniciar();
               
        String idUsuario = "";
        String nombreUsuario = "";
        String apellidoUsuario = "";
        
        //Variables que se usan para el menú
        boolean salirDelMenu = false;
        
        //Variables para la opciones de Gerencia
        Gerencia gerenteIniciado = null;
        Medico medicoIniciado = null;
        Enfermero enfermeroIniciado = null;
        boolean salirsino = false;
        boolean idValido = false;
        String idMedicoCitaPaciente = "";
        String idEnfermeroCitaPaciente = "";

//En principio no vale para nada        
//        for (int i = 0; i < listaHabitaciones.length; i++) {
//            listaHabitaciones[i] = new Habitacion(i + 1, true, ""); // Por ejemplo
//        }
        
        
        do{																	//Bucle para no salir del menú
	        //INICIO DEL MENÚ//
	        Scanner scanner = new Scanner(System.in);
	        do{
	        	idValido = false;
	        	System.out.println("╔═══════════════════════════════════════╗");
                System.out.println("║    Bienvenido al Sistema de gestión   ║");
                System.out.println("║              del Hospital             ║");
                System.out.println("╠═══════════════════════════════════════╣");
                System.out.println("║                                       ║");
                System.out.println("║         Por favor, inicie sesión      ║");
                System.out.println("║                                       ║");
                System.out.println("╚═══════════════════════════════════════╝");
		   		System.out.println("\tSSM123 - Médico");
		   		System.out.println("\tSSE123 - Enfermero");
		   		System.out.println("\tSNG123 - Gerencia\n");
		   		System.out.println("Introduzca su ID: ");

	            String idUsuario2 = scanner.nextLine().toUpperCase();						//Se pide por pantalla un id de usuario
	//            int longCodigo = cadena.length();
	            
	         // Iterar sobre listaStaff para comprobar si el ID existe en el sistema
	            for (Staff staff : listaStaff) {
	                if ((staff.getIdStaff().equals(idUsuario2))&&(staff.isAlta())) { 			// Suponiendo que cada objeto de Staff tiene un método getId()
	                    idValido = true;									//Se pone la variable idValido a true, ya que se ha encontrado un usuario que coindide con ese id en el array listaStaff
	                    idUsuario = idUsuario2;								
	                    nombreUsuario = staff.getNombre();
	                    apellidoUsuario = staff.getApellido();
	                    break; 												// Si encuentra el ID, salir del bucle
	                }
	            }
	
	            
	            if (idValido) {
	            	System.out.println("¡Bienvenido al sistema, " + nombreUsuario + " " + apellidoUsuario + " (" + idUsuario + ")!\n\n");
	            } else {
	                System.out.println("El ID introducido no es válido, o no está dado de alta en el sistema.");
	                idValido = false;
	            }
			}while(!idValido);
	           
	            String codigo = idUsuario.substring(0, 3);     //substring almacena el código numérico de cada integrante del hospital.
	            codigo = codigo.toUpperCase();
	            
	            
	        switch(codigo){
	            
	            case "SSM":
	            	
	            	do{
	            		System.out.println("╔════════════════════════════════════════════════════════════╗");
                        System.out.println("║              Opciones que puede realizar el Médico:        ║");
                        System.out.println("╠════════════════════════════════════════════════════════════╣");
                        System.out.println("║                                                            ║");
                        System.out.println("║  A) Dar de ALTA a Alumnos del hospital                     ║");
                        System.out.println("║  B) Dar de ALTA a Pacientes del hospital                   ║");
                        System.out.println("║  C) Dar CITA a Pacientes del hospital                      ║");
                        System.out.println("║  D) ACTUALIZAR Historial clínico de pacientes del hospital ║");
                        System.out.println("║  E) IMPRIMIR CALENDARIO de citas                           ║");
                        System.out.println("║  F) Dar de ALTA a Pacientes Ingresados                     ║");
                        System.out.println("║  G) Dar de BAJA a Pacientes Ingresados                     ║");
                        System.out.println("║                                                            ║");
                        System.out.println("║  S) Salir del programa                                     ║");
                        System.out.println("║                                                            ║");
                        System.out.println("╚════════════════════════════════════════════════════════════╝");
		                
		                Scanner sc = new Scanner(System.in);
		                System.out.println("\nIntroduce un caracter:");
		                char caracter = sc.next().toUpperCase().charAt(0);
		
		                switch(caracter){ 
		                    case 'A':
		                    	
		                    	for (Medico medico : listaMedicos) {
		                    	    if (medico instanceof Medico && medico.getIdStaff().equals(idUsuario)) {
		                    	        medicoIniciado = (Medico) medico;				//convertir explícitamente a un objeto de tipo 'Gerenecia';
		                    	        break;
		                    	    }
		                    	}
		
		                    	Medico.altaAlumno(listaAlumnos, listaStaff, listaAlumnosEnf, listaAlumnosMed, listaMedicos, listaEnfermeros, listaUformacion, listaCitas);
		                    	
		                        break; 			//Break del case A
		                    case 'B':
		                    	
		                    	for (Medico medico : listaMedicos) {
		                    	    if (medico instanceof Medico && medico.getIdStaff().equals(idUsuario)) {
		                    	        medicoIniciado = (Medico) medico;				//convertir explícitamente a un objeto de tipo 'Gerenecia';
		                    	        break;
		                    	    }
		                    	}
		
		                    	Medico.altaPaciente(listaPacientes, listaMedicos);
		                    	
		                        break; 			//Break del case B
		                        
		                    case 'C':
		                    	
		                    	for (Medico medico : listaMedicos) {
		                    	    if (medico instanceof Medico && medico.getIdStaff().equals(idUsuario)) {
		                    	        medicoIniciado = (Medico) medico;				//convertir explícitamente a un objeto de tipo 'Gerenecia';
		                    	        idMedicoCitaPaciente = medico.getIdStaff();
		                    	        break;
		                    	    }
		                    	}
		                    	
		                    	Medico.citaPaciente(listaPacientes, listaMedicos, listaCitas, idMedicoCitaPaciente);
		                    	
		                        break; 			//Break del case C
		                 
		                    case 'D':
		                    	
		                    	for (Medico medico : listaMedicos) {
		                    	    if (medico instanceof Medico && medico.getIdStaff().equals(idUsuario)) {
		                    	        medicoIniciado = (Medico) medico;				//convertir explícitamente a un objeto de tipo 'Gerenecia';
		                    	        break;
		                    	    }
		                    	}
		                    	
		                    	Medico.actualizarExpediente(listaPacientes);
		                    	
		                        break; 			//Break del case D
		                        
		                    case 'E':
		                    	
		                    	for (Medico medico : listaMedicos) {
		                    	    if (medico instanceof Medico && medico.getIdStaff().equals(idUsuario)) {
		                    	        medicoIniciado = (Medico) medico;				//convertir explícitamente a un objeto de tipo 'Gerenecia';
		                    	        idMedicoCitaPaciente = medico.getIdStaff();
		                    	        break;
		                    	    }
		                    	}
		                    	
		                    	Medico.consultaCalendarioStaff(listaCitas, idMedicoCitaPaciente);
		                    	
		                        break; 			//Break del case E
		                        
		                    case 'F':
		                    	
		                    	for (Medico medico : listaMedicos) {
		                    	    if (medico instanceof Medico && medico.getIdStaff().equals(idUsuario)) {
		                    	        medicoIniciado = (Medico) medico;				//convertir explícitamente a un objeto de tipo 'Gerenecia';
		                    	        break;
		                    	    }
		                    	}
		                    	
		                    	Medico.altaIngresados(listaPacientes, listaHabitaciones);
		                    	
		                        break; 			//Break del case E
		                        
		                    case 'G':
		                    	
		                    	for (Medico medico : listaMedicos) {
		                    	    if (medico instanceof Medico && medico.getIdStaff().equals(idUsuario)) {
		                    	        medicoIniciado = (Medico) medico;				//convertir explícitamente a un objeto de tipo 'Gerenecia';
		                    	        break;
		                    	    }
		                    	}
		                    	
		                    	Medico.bajaIngresados(listaPacientes, listaHabitaciones);
		                    	
		                        break; 			//Break del case E
		                        
		                    case 'S':
		                    	
		                    	salirsino = false;
		                    	
		                    	break;
		                        
		                }

	                }while(salirsino);
	            	
	                break;
	            case "SSE":
		            

	            	do{
	            	    System.out.println("╔════════════════════════════════════════════════════════════╗");
                        System.out.println("║           Opciones que puede realizar el Enfermero:        ║");
                        System.out.println("╠════════════════════════════════════════════════════════════╣");
                        System.out.println("║                                                            ║");
                        System.out.println("║  A) Dar de ALTA a Alumnos del hospital                     ║");
                        System.out.println("║  B) Dar de ALTA a Pacientes del hospital                   ║");
                        System.out.println("║  C) Dar CITA a Pacientes del hospital                      ║");
                        System.out.println("║  D) ACTUALIZAR Historial clínico de pacientes del hospital ║");
                        System.out.println("║  E) IMPRIMIR CALENDARIO de citas                           ║");
                        System.out.println("║                                                            ║");
                        System.out.println("║  S) Salir del programa                                     ║");
                        System.out.println("║                                                            ║");
                        System.out.println("╚════════════════════════════════════════════════════════════╝");

		                
		                Scanner sc = new Scanner(System.in);
		                System.out.println("\nIntroduce un caracter:");
		                char caracter = sc.next().toUpperCase().charAt(0);
		
		                switch(caracter){
		                    case 'A':
		                    	
		                    	for (Enfermero enfermero : listaEnfermeros) {
		                    	    if (enfermero instanceof Enfermero && enfermero.getIdStaff().equals(idUsuario)) {
		                    	        enfermeroIniciado = (Enfermero) enfermero;				//convertir explícitamente a un objeto de tipo 'Gerenecia';
		                    	        break;
		                    	    }
		                    	}
		
		                    	Enfermero.altaAlumno(listaAlumnos, listaStaff, listaAlumnosEnf, listaAlumnosMed, listaMedicos, listaEnfermeros, listaUformacion, listaCitas);
		                    	
		                        break; 			//Break del case A
		                        
		                    case 'B':
		                    	
		                    	for (Enfermero enfermero : listaEnfermeros) {
		                    	    if (enfermero instanceof Enfermero && enfermero.getIdStaff().equals(idUsuario)) {
		                    	    	enfermeroIniciado = (Enfermero) enfermero;				//convertir explícitamente a un objeto de tipo 'Gerenecia';
		                    	        break;
		                    	    }
		                    	}
		
		                    	Enfermero.altaPaciente(listaPacientes, listaMedicos);
		                    	
		                        break; 	
		                       
		                    case 'C':
		                    	
		                    	for (Enfermero enfermero : listaEnfermeros) {
		                    	    if (enfermero instanceof Enfermero && enfermero.getIdStaff().equals(idUsuario)) {
		                    	    	enfermeroIniciado = (Enfermero) enfermero;				//convertir explícitamente a un objeto de tipo 'Gerenecia';
		                    	        idEnfermeroCitaPaciente = enfermero.getIdStaff();
		                    	        break;
		                    	    }
		                    	}
		                    	
		                    	Enfermero.citaPaciente(listaPacientes, listaMedicos, listaCitas, idEnfermeroCitaPaciente);
		                    	
		                        break; 			//Break del case C
		                        
		                    case 'D':
		                    	
		                    	for (Enfermero enfermero : listaEnfermeros) {
		                    	    if (enfermero instanceof Enfermero && enfermero.getIdStaff().equals(idUsuario)) {
		                    	    	idMedicoCitaPaciente = enfermero.getIdStaff();
		                    	        break;
		                    	    }
		                    	}
		                    	
		                    	Enfermero.actualizarExpediente(listaPacientes);
		                    	
		                        break; 			//Break del case D
		                        
		                    case 'E':
		                    	
		                    	for (Enfermero enfermero : listaEnfermeros) {
		                    	    if (enfermero instanceof Enfermero && enfermero.getIdStaff().equals(idUsuario)) {
		                    	        enfermeroIniciado = (Enfermero) enfermero;				//convertir explícitamente a un objeto de tipo 'Gerenecia';
		                    	        idEnfermeroCitaPaciente = enfermero.getIdStaff();
		                    	        break;
		                    	    }
		                    	}
		                    	
		                    	Enfermero.consultaCalendarioStaff(listaCitas, idEnfermeroCitaPaciente);
		                    	
		                        break; 			//Break del case E
		                        
		                    case 'S':
	                    	
		                    	salirsino = false;
		                    	
		                    	break;
		                }
	                }while(salirsino);
	            	
	            	
	            	
	            	
	                break;
	            case "SNG":
	
	            	do{
        	            System.out.println("╔════════════════════════════════════════════════════════════╗");
                        System.out.println("║            Opciones que puede realizar el Gerente:         ║");
                        System.out.println("╠════════════════════════════════════════════════════════════╣");
                        System.out.println("║                                                            ║");
                        System.out.println("║  A) Dar de ALTA a trabajadores del hospital                ║");
                        System.out.println("║  B) Dar de BAJA a trabajadores del hospital                ║");
                        System.out.println("║  C) Dar de ALTA a Alumnos del hospital                     ║");
                        System.out.println("║  D) BUSCAR empleados del hospital                          ║");
                        System.out.println("║                                                            ║");
                        System.out.println("║  S) Salir del programa                                     ║");
                        System.out.println("║                                                            ║");
                        System.out.println("╚════════════════════════════════════════════════════════════╝");
		                
		                Scanner sc = new Scanner(System.in);
		                System.out.println("\nIntroduce un caracter:");
		                char caracter = sc.next().toUpperCase().charAt(0);
		
		                
		                switch(caracter){
		                    case 'A':
		                    	
		                    	for (Staff staff : listaStaff) {
		                    	    if (staff instanceof Gerencia && staff.getIdStaff().equals(idUsuario)) {
		                    	        gerenteIniciado = (Gerencia) staff;				//convertir explícitamente a un objeto de tipo 'Gerenecia';
		                    	        break;
		                    	    }
		                    	}
		
	//	                    	gerenteIniciado.altaPersonal(Hospital.listaStaff);
		                    	Gerencia.altaPersonal(listaStaff, listaMedicos, listaEnfermeros, listaGerentes);
		                            
		                        break; 			//Break del case A
		                    case 'B':
		                    	
		                    	for (Staff staff : listaStaff) {
		                    	    if (staff instanceof Gerencia && staff.getIdStaff().equals(idUsuario)) {
		                    	        gerenteIniciado = (Gerencia) staff;				//convertir explícitamente a un objeto de tipo 'Gerenecia';
		                    	        break;
		                    	    }
		                    	}
		
		                    	Gerencia.bajaPersonal(listaStaff, listaMedicos, listaEnfermeros, listaGerentes);
		                    	
		                        break; 			//Break del case B
		                        
		                    case 'C':
		                    	
		                    	for (Staff staff : listaStaff) {
		                    	    if (staff instanceof Gerencia && staff.getIdStaff().equals(idUsuario)) {
		                    	        gerenteIniciado = (Gerencia) staff;				//convertir explícitamente a un objeto de tipo 'Gerenecia';
		                    	        break;
		                    	    }
		                    	}
		
		                    	Gerencia.altaAlumno(listaAlumnos, listaStaff, listaAlumnosEnf, listaAlumnosMed, listaMedicos, listaEnfermeros, listaUformacion, listaCitas);
		                    	
		                        break; 			//Break del case B
		                        
		                    case 'D':
		                    	
		                    	for (Staff staff : listaStaff) {
		                    	    if (staff instanceof Gerencia && staff.getIdStaff().equals(idUsuario)) {
		                    	        gerenteIniciado = (Gerencia) staff;				//convertir explícitamente a un objeto de tipo 'Gerenecia';
		                    	        break;
		                    	    }
		                    	}
		
		                    	Gerencia.busquedaEmpleados(listaStaff);
		                    	
		                        break; 			//Break del case B   
		                        
		                        
		                    case 'S':
		                    	
		                    	salirsino = false;
		                    	
		                    	break;
		                }

		                
	                }while(salirsino);
	        
                break;
            case "SNA":
                break;
	        
	        }
	        
		    System.out.println("\nDeseas salir del programa (S/N)");
	        Scanner sc3 = new Scanner(System.in);
	        char caracter3 = sc3.next().toUpperCase().charAt(0);		//Se pasa a Mayúscula.
	        
	        if (caracter3 == 'S') {
	            salirDelMenu = true;
	        } else if (caracter3 == 'N') {
	            salirDelMenu = false;
	        } else {
	            System.out.println("Opción inválida, por favor ingresa S o N.");
	            salirDelMenu = false; // Si la opción no es válida, continuamos en el menú
	        }
        
        }while(!salirDelMenu);
        
        
        System.out.println("Has salido del programa.");
//        System.out.println("\n\nMostrando la lista de Staff");
//        for(Staff staff: listaStaff) {
//        	System.out.println("Nombre: " + staff.getNombre() + " Id: " + staff.getIdStaff());
//        }
//        
//        
//        System.out.println("\n\nMostrando la lista de pacientes\n\n");
//        for(Paciente paciente: listaPacientes){
//        	System.out.println("Nombre: " + paciente.getNombre() + " Id: " + paciente.getIdPaciente() + " alta: " + paciente.isAlta());
//        }
//        
//        System.out.println("\n\nMostando la lista de citas\n\n");
//        for(Cita cita: listaCitas){
//        	System.out.println("Id paciente: "+ cita.getIdPaciente() + " Id medico " + cita.getIdEspecialista());
//        }
    }
    
    public static void Iniciar(){
                
        //Voy a instanciar las distintas unidades
        listaUformacion.add(new UnidadFormacion("Cardiología", false));
        listaUformacion.add(new UnidadFormacion("Oncología", true));
        listaUformacion.add(new UnidadFormacion("Neurología", true));
        listaUformacion.add(new UnidadFormacion("Pediatria", false));
        listaUformacion.add(new UnidadFormacion("Cirugía", true));
        
    	UnidadFormacion unidad1 = listaUformacion.get(0);
    	UnidadFormacion unidad2 = listaUformacion.get(1);
    	UnidadFormacion unidad3 = listaUformacion.get(2);
    	UnidadFormacion unidad4 = listaUformacion.get(3);
    	UnidadFormacion unidad5 = listaUformacion.get(4);
        
    	
    	//3. Alumnos
    	//3.1 AlumnosEnf
    	listaAlumnosEnf.add(new AlumnoEnf("Marina", "López", 1, "AEO01", "SSE124", "Universidad A", unidad1));
    	listaAlumnosEnf.add(new AlumnoEnf("Alejandro", "Sánchez", 2, "AEO02", "SSE125", "Universidad B", unidad2));
    	listaAlumnosEnf.add(new AlumnoEnf("Luisa", "Martínez", 3, "AEO03", "SSE126", "Universidad C", unidad3));
    	listaAlumnosEnf.add(new AlumnoEnf("Carlos", "Pérez", 1, "AEO04", "SSE127", "Universidad D", unidad4));
    	listaAlumnosEnf.add(new AlumnoEnf("Valentina", "Martínez", 2, "AEO05", "SSM124", "Universidad E", unidad5));
        listaAlumnos.addAll(listaAlumnosEnf);
        //3.2 AlumnosMed
    	listaAlumnosMed.add(new AlumnoMedic("Ana", "García", 1, "AMO01", "SSM124", "Universidad A", unidad1));
    	listaAlumnosMed.add(new AlumnoMedic("Javier", "Pérez", 2, "AMO02", "SSM125", "Universidad B", unidad2));
    	listaAlumnosMed.add(new AlumnoMedic("Laura", "Fernández", 3, "AMO03", "SSM126", "Universidad C", unidad3));
    	listaAlumnosMed.add(new AlumnoMedic("David", "Martínez", 1, "AMO04", "SSM127", "Universidad D", unidad4));
    	listaAlumnosMed.add(new AlumnoMedic("Elena", "Sánchez", 2, "AMO05", "SSM128", "Universidad E", unidad5));
    	listaAlumnos.addAll(listaAlumnosMed);
    	
    	
        //Instanciar personas
    	
    	//1.Staff
    	//1.1 Sanitario
    	//1.1.1 Médico
    	listaMedicos.add(new Medico("María", "García", "SSM121", 5500.0, 2, false));
    	listaMedicos.add(new Medico("Laura", "López", "SSM122", 4800.0, 3, true));
    	listaMedicos.add(new Medico("Laura", "Martínez", "SSM123", 5100.0, 2, true));
    	listaMedicos.add(new Medico("Luis", "Rodríguez", "SSM124", 4900.0, 1, true));
    	listaMedicos.add(new Medico("Ana", "Sánchez", "SSM125", 5200.0, 1, false));
    	listaMedicos.add(new Medico("Pedro", "Gómez", "SSM126", 5300.0, 2, true));
    	listaMedicos.add(new Medico("Elena", "Díaz", "SSM127", 5400.0, 3, false));
    	listaMedicos.add(new Medico("Mario", "Hernández", "SSM128", 5600.0, 2, true));
    	listaMedicos.add(new Medico("Sofía", "Pérez", "SSM129", 4700.0, 1, false));
    	listaMedicos.add(new Medico("Jorge", "Fernández", "SSM130", 5800.0, 1, true));
    	listaStaff.addAll(listaMedicos);

        
        //1.1.2 Enfermero
    	listaEnfermeros.add(new Enfermero("Alejandra", "Ramírez", "SSE121", 3500.0, 2, false));
    	listaEnfermeros.add(new Enfermero("Gabriel", "Martínez", "SSE122", 3000.0, 3, true));
    	listaEnfermeros.add(new Enfermero("Lucía", "González", "SSE123", 3200.0, 2, false));
    	listaEnfermeros.add(new Enfermero("Diego", "Fernández", "SSE124", 3100.0, 3, true));
    	listaEnfermeros.add(new Enfermero("Marina", "López", "SSE125", 3300.0, 1, false));
    	listaEnfermeros.add(new Enfermero("Juan", "Sánchez", "SSE126", 3400.0, 1, true));
    	listaEnfermeros.add(new Enfermero("Laura", "Díaz", "SSE127", 3600.0, 3, false));
    	listaEnfermeros.add(new Enfermero("Andrés", "Hernández", "SSE128", 3700.0, 1, true));
    	listaEnfermeros.add(new Enfermero("Valentina", "Pérez", "SSE129", 2800.0, 1, false));
    	listaEnfermeros.add(new Enfermero("Marcela", "Gómez", "SSE130", 3900.0, 1, true));
    	listaStaff.addAll(listaEnfermeros);

        
        //1.2 No Sanitario
        //1.2.1 Gerencia
    	listaGerentes.add(new Gerencia("Marcelo", "Fernández", "SNG121", 3000.0, 1, true));
    	listaGerentes.add(new Gerencia("Roberto", "González", "SNG122", 3200.0, 2, true));
    	listaGerentes.add(new Gerencia("Carmen", "Díaz", "SNG123", 3100.0, 3, true));
    	listaGerentes.add(new Gerencia("Fernanda", "López", "SNG124", 3300.0, 3, false));
    	listaGerentes.add(new Gerencia("José", "Sánchez", "SNG125", 3400.0, 2, true));
    	listaGerentes.add(new Gerencia("Marta", "Hernández", "SNG126", 3600.0, 2, false));
    	listaGerentes.add(new Gerencia("Lucas", "Pérez", "SNG127", 3700.0, 2, true));
    	listaGerentes.add(new Gerencia("Valeria", "Gómez", "SNG128", 2800.0, 2, false));
    	listaGerentes.add(new Gerencia("Sebastián", "Ramírez", "SNG129", 3900.0, 2, true));
    	listaStaff.addAll(listaGerentes);

        
        //3.2 Pacientes
        //String nombre, String apellido, int edad, String historialClinico, String diagnostico, String tratamiento, boolean seguro, boolean ingresado, String idMedico, String idPaciente, boolean alta
        listaPacientes.add(new Paciente("Juan", "Pérez", 35, "Diagnostico: Cáncer de pulmón\nTratamiento: Quimioterapia", "Gripe", "Descanso y medicamentos", false, false, "SSM124", "POO01", true));
        listaPacientes.add(new Paciente("María", "Gómez", 40, "", "Diagnostico: Diabetes\nTratamiento: Tratamiento de insulina", "Inmovilización y fisioterapia", false, false, "SSM133", "POO02", true));
        listaPacientes.add(new Paciente("Pedro", "Sánchez", 25, "Diagnostico: Fiebre\nTratamiento: Antipiréticos", "Dolor de cabeza", "Analgésicos", true, false, "SSM125", "POO03", true));
        listaPacientes.add(new Paciente("Laura", "Martínez", 55, "Diagnostico: Fractura de muñeca\nTratamiento: Escayola", "", "", true, false, "SSM128", "POO04", false));
        listaPacientes.add(new Paciente("Luis", "Hernández", 30, "Diagnostico: Esguince de tobillo\nTratamiento: Bendaje", "", "", false, false, "SSM130", "POO05", false));
        listaPacientes.add(new Paciente("Ana", "López", 45, "Diagnostico: Cáncer de próstatan\nTratamiento: Radioterapia", "Niveles altos de azúcar en la sangre", "Insulina y control de dieta", true, false, "SSM126", "POO06", true));
        listaPacientes.add(new Paciente("Carlos", "García", 20, "Diagnostico: Traumatismo\nTratamiento: Analgésicos", "", "", false, false, "SSM132", "POO07", false));
        listaPacientes.add(new Paciente("Elena", "Fernández", 60, "Diagnostico: Insomnio\nTratamiento: Melatonina", "", "", true, false, "SSM124", "POO08", false));
        listaPacientes.add(new Paciente("Mario", "Díaz", 42, "Diagnostico: Insomnio\\nTratamiento: Melatonina", "", "", false, false, "SSM127", "POO09", false));
        listaPacientes.add(new Paciente("Raquel", "Ruiz", 28, "Diagnostico: Niveles altos de azúcar en la sangre\nTratamiento: Insulina", "Dificultad para respirar", "Inhaladores y seguimiento médico", true, true, "SSM129", "POO010", true));

        //public Cita(int diaCita, int mesCita, int annoCita, String idEspecialista, String idPaciente, int cita, boolean alumno, String idAlumno, int turnoCita) {

     // Instancia de las citas
        listaCitas.add(new Cita(10, 5, 2024, "SSM124", "POO01", 1, false, "", 1));
        listaCitas.add(new Cita(12, 5, 2024, "SSM124", "POO02", 1, false, "", 2));
        listaCitas.add(new Cita(15, 5, 2024, "SSM124", "POO03", 2, false, "", 1));

        listaCitas.add(new Cita(11, 5, 2024, "SSM125", "POO04", 1, false, "", 2));
        listaCitas.add(new Cita(13, 5, 2024, "SSM125", "POO05", 1, false, "", 1));
        listaCitas.add(new Cita(16, 5, 2024, "SSM125", "POO06", 2, false, "", 2));

        listaCitas.add(new Cita(14, 5, 2024, "SSM121", "POO07", 1, false, "", 1));
        listaCitas.add(new Cita(17, 5, 2024, "SSM121", "POO08", 1, false, "", 2));
        listaCitas.add(new Cita(19, 5, 2024, "SSM121", "POO09", 2, false, "", 1));

        listaCitas.add(new Cita(18, 5, 2024, "SSM122", "POO10", 1, false, "", 2));
        listaCitas.add(new Cita(20, 5, 2024, "SSM122", "POO01", 1, false, "", 1));
        listaCitas.add(new Cita(22, 5, 2024, "SSM122", "POO02", 2, false, "", 2));

        listaCitas.add(new Cita(21, 5, 2024, "SSM123", "POO03", 1, false, "", 1));
        listaCitas.add(new Cita(23, 5, 2024, "SSM123", "POO04", 1, false, "", 2));
        listaCitas.add(new Cita(25, 5, 2024, "SSM123", "POO05", 2, false, "", 1));

        listaCitas.add(new Cita(24, 5, 2024, "SSM124", "POO06", 1, false, "", 2));
        listaCitas.add(new Cita(26, 5, 2024, "SSM124", "POO07", 1, false, "", 1));
        listaCitas.add(new Cita(28, 5, 2024, "SSM124", "POO08", 2, false, "", 2));

        listaCitas.add(new Cita(27, 5, 2024, "SSM125", "POO09", 1, false, "", 1));
        listaCitas.add(new Cita(29, 5, 2024, "SSM125", "POO010", 2, false, "", 2));
        listaCitas.add(new Cita(31, 5, 2024, "SSM125", "POO01", 2, false, "", 1));

        listaCitas.add(new Cita(30, 5, 2024, "SSM125", "POO02", 1, false, "", 2));
        listaCitas.add(new Cita(2, 6, 2024, "SSM125", "POO03", 1, false, "", 1));
        listaCitas.add(new Cita(4, 6, 2024, "SSM125", "POO04", 2, false, "", 2));

        listaCitas.add(new Cita(3, 6, 2024, "SSM126", "POO05", 1, false, "", 1));
        listaCitas.add(new Cita(5, 6, 2024, "SSM126", "POO06", 1, false, "", 2));
        listaCitas.add(new Cita(7, 6, 2024, "SSM126", "POO07", 2, false, "", 1));

        listaCitas.add(new Cita(6, 6, 2024, "SSM129", "POO08", 1, false, "", 2));
        listaCitas.add(new Cita(8, 6, 2024, "SSM129", "POO09", 1, false, "", 1));
        listaCitas.add(new Cita(10, 6, 2024, "SSM129", "POO010", 2, false, "", 2));

        listaCitas.add(new Cita(10, 5, 2024, "SSE124", "POO01", 1, false, "", 1));
        listaCitas.add(new Cita(12, 5, 2024, "SSE124", "POO02", 1, false, "", 2));
        listaCitas.add(new Cita(15, 5, 2024, "SSE124", "POO03", 2, false, "", 1));

        listaCitas.add(new Cita(11, 5, 2024, "SSE125", "POO04", 1, false, "", 2));
        listaCitas.add(new Cita(13, 5, 2024, "SSE125", "POO05", 1, false, "", 1));
        listaCitas.add(new Cita(16, 5, 2024, "SSE125", "POO06", 2, false, "", 2));

        listaCitas.add(new Cita(14, 5, 2024, "SSE121", "POO07", 1, false, "", 1));
        listaCitas.add(new Cita(17, 5, 2024, "SSE121", "POO08", 1, false, "", 2));
        listaCitas.add(new Cita(19, 5, 2024, "SSE121", "POO09", 2, false, "", 1));

        listaCitas.add(new Cita(18, 5, 2024, "SSE122", "POO10", 1, false, "", 2));
        listaCitas.add(new Cita(20, 5, 2024, "SSE122", "POO01", 1, false, "", 1));
        listaCitas.add(new Cita(22, 5, 2024, "SSE122", "POO02", 2, false, "", 2));

        listaCitas.add(new Cita(21, 5, 2024, "SSE123", "POO03", 1, false, "", 1));
        listaCitas.add(new Cita(23, 5, 2024, "SSE123", "POO04", 1, false, "", 2));
        listaCitas.add(new Cita(25, 5, 2024, "SSE123", "POO05", 2, false, "", 1));

        listaCitas.add(new Cita(24, 5, 2024, "SSE124", "POO06", 1, false, "", 2));
        listaCitas.add(new Cita(26, 5, 2024, "SSE124", "POO07", 1, false, "", 1));
        listaCitas.add(new Cita(28, 5, 2024, "SSE124", "POO08", 2, false, "", 2));

        listaCitas.add(new Cita(27, 5, 2024, "SSE125", "POO09", 1, false, "", 1));
        listaCitas.add(new Cita(29, 5, 2024, "SSE125", "POO010", 1, false, "", 2));
        listaCitas.add(new Cita(31, 5, 2024, "SSE125", "POO01", 2, false, "", 1));

        listaCitas.add(new Cita(30, 5, 2024, "SSE125", "POO02", 1, false, "", 2));
        listaCitas.add(new Cita(2, 6, 2024, "SSE125", "POO03", 1, false, "", 1));
        listaCitas.add(new Cita(4, 6, 2024, "SSE125", "POO04", 2, false, "", 2));

        listaCitas.add(new Cita(3, 6, 2024, "SSE126", "POO05", 1, false, "", 1));
        listaCitas.add(new Cita(5, 6, 2024, "SSE126", "POO06", 1, false, "", 2));
        listaCitas.add(new Cita(7, 6, 2024, "SSE126", "POO07", 2, false, "", 1));

        listaCitas.add(new Cita(6, 6, 2024, "SSE129", "POO08", 1, false, "", 2));
        listaCitas.add(new Cita(8, 6, 2024, "SSE129", "POO09", 1, false, "", 1));
        listaCitas.add(new Cita(10, 6, 2024, "SSE129", "POO010", 2, false, "", 2));

    	//Uso addAll para Almacenar los ArrayList dentro del ArrayList de Staff.
    }
}