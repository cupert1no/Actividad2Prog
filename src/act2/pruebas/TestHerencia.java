package act2.pruebas;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import act2.beans.Camion;
import act2.beans.Furgoneta;
import act2.beans.Vehiculo;

public class TestHerencia {

	
	/* * ¡Buenas, Tomás! 
	 * Para el desarrollo de esta actividad me he apoyado en Gemini como guía.
	 * He implementado el uso de colecciones (List, Map y Map.Entry) y la API Java Time 
	 * con LocalDate para la gestión de fechas.
	 *
	 * Además, he estado profundizando en conceptos de polimorfismo como el Casting 
	 * (tanto Upcasting como Downcasting), el uso de 'instanceof' y el procesamiento 
	 * de datos con Streams. Aunque la curva de aprendizaje está siendo exigente, 
	 * estoy asimilando la lógica detrás de cada herramienta para entender el 
	 * funcionamiento del código en su totalidad para poder ir poco a poco
	 * haciendo todo yo desde 0.
	 */

   
    private static List<Vehiculo> vehiculos;
    private static Scanner leer;

    public static void main(String[] args) {
    
        vehiculos = new ArrayList<>();
        leer = new Scanner(System.in);

       
        cargarVehiculos();            
        listarVehiculos();              
        mostrarDatosEspecificos();     
        mostrarCargaDisponible();       
    }

    private static void cargarVehiculos() {
        System.out.println(" -CARGANDO VEHÍCULOS- ");
        
        Camion c1 = new Camion("1111-AAA", "Volvo", "FH16", 50000, 30.0, 25000, 20000, 4);
        Camion c2 = new Camion("2222-BBB", "Scania", "S500", 120000, 28.5, 24000, 5000, 4);
        
        Furgoneta f1 = new Furgoneta("3333-CCC", "Ford", "Transit", 15000, 9.5, 10.0, 5.0);
        Furgoneta f2 = new Furgoneta("4444-DDD", "Mercedes", "Vito", 30000, 10.2, 12.0, 11.0); // Casi llena

        vehiculos.add(c1);
        vehiculos.add(c2);
        vehiculos.add(f1);
        vehiculos.add(f2);
        
        System.out.println("Vehículos cargados correctamente.\n");
    }

   
    private static void listarVehiculos() {
        System.out.println(" -LISTADO GENERAL DE VEHÍCULOS- ");
        for (Vehiculo v : vehiculos) {
            System.out.println("Vehículo: " + v.getMarca() + " " + v.getModelo() + 
                               " [" + v.getMatricula() + "]");
        }
        System.out.println();
    }

  
    private static void mostrarDatosEspecificos() {
        System.out.println(" -DATOS ESPECÍFICOS (Downcasting)- ");
        
        for (Vehiculo v : vehiculos) {
            System.out.print("Matrícula " + v.getMatricula() + ": ");

            if (v instanceof Camion) {
                Camion c = (Camion) v; 
                System.out.println("Es un CAMIÓN -> Capacidad Carga: " + c.getCapacidadCargaKg() + " Kg");
            } 
            else if (v instanceof Furgoneta) {
                Furgoneta f = (Furgoneta) v; 
                System.out.println("Es una FURGONETA -> Volumen Carga: " + f.getVolumenCargaM3() + " m3");
            }
        }
        System.out.println();
    }

    private static void mostrarCargaDisponible() {
        System.out.println(" -CARGA DISPONIBLE (Polimorfismo)- ");
        
        for (Vehiculo v : vehiculos) {
            double disponible = v.cargaDisponible();
            
            System.out.println("Vehículo " + v.getMatricula() + 
                               " (" + v.getClass().getSimpleName() + ")" +
                               " -> Disponible: " + disponible);
        }
        System.out.println();
    }
}