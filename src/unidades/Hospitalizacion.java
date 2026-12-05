package unidades;
import personas.Staff;
import java.util.ArrayList;

public class Hospitalizacion extends Unidad{

    private static Habitacion[] listaHabitaciones = new Habitacion[90];
    
    public Hospitalizacion(String nombre) {

        super(nombre);
        
    }
    
    //Instancio aquí las diferentes habitaciones ya que quiero declarar en Hospitalizacion las diferentes habitaciones.
    //No existe violación del polimorfismo debido a que la variable listaHabitaciones en esta clase es private, lo que significa que solo es accesible dentro de la misma clase.
    static {
        for (int i = 0; i < listaHabitaciones.length; i++) {
            listaHabitaciones[i] = new Habitacion(i + 1, true, "");
        }
    }
    
    public static Habitacion[] getListaHabitaciones() {
        return listaHabitaciones;
    }

    
}
