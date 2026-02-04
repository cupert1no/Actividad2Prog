package act2.pruebas;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

// Importaciones de tus clases
import act2.beans.Camion;
import act2.beans.Empleado;
import act2.beans.Furgoneta;
import act2.beans.Ruta;
import act2.logica.GestionRutas;
import act2.logica.InterfaceGestionRutas;

public class TestGestionRutas {
	
	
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

    private static InterfaceGestionRutas irutas = new GestionRutas();
    private static Scanner leer = new Scanner(System.in);

    public static void main(String[] args) {
        
        cargarDatosDePrueba();

        System.out.println(" -INICIO TEST GESTIÓN RUTAS- \n");

        testListarPorEmpleado();
        testListarPorVehiculo();
        testListarPorDestino();
        testListarPorIntervaloFechas();
        
        testMapaKmPorVehiculo();
        testMapaKmPorTipoVehiculo();

        System.out.println("\n -FIN DE LAS PRUEBAS- ");
    }

    private static void cargarDatosDePrueba() {
        System.out.println("Cargando datos de prueba.");

        // Empleados
        Empleado emp1 = new Empleado("1111A", "Javier", "de Rojas", "derojas@mail.com", "H");
        Empleado emp2 = new Empleado("2222B", "Nerea", "Ortuño", "ortuno@mail.com", "M");

        // Vehículos
        Camion c1 = new Camion("CAM-123", "Volvo", "FH", 100000, 30.0, 20000, 15000, 4);
        Furgoneta f1 = new Furgoneta("FUR-456", "Ford", "Transit", 50000, 10.0, 15.0, 5.0);

        // Rutas
        Ruta r1 = new Ruta(1, LocalDate.of(2023, 10, 1), "Sevilla", "Madrid", c1, emp1, 600.0, 10000.0);
        Ruta r2 = new Ruta(2, LocalDate.of(2023, 10, 15), "Madrid", "Barcelona", f1, emp2, 800.0, 200.0);
        Ruta r3 = new Ruta(3, LocalDate.of(2023, 11, 05), "Valencia", "Alicante", c1, emp1, 200.0, 5000.0);

        irutas.addRuta(r1);
        irutas.addRuta(r2);
        irutas.addRuta(r3);
        System.out.println("--> Datos cargados correctamente.\n");
    }

    private static void testListarPorEmpleado() {
        System.out.println(" -PRUEBA: Rutas por Empleado (1111A)- ");
        List<Ruta> res = irutas.rutasPorEmpleado("1111A");
        for (Ruta r : res) {
            System.out.println("Ruta " + r.getIdRuta() + ": " + r.getOrigen() + " -> " + r.getDestino());
        }
        System.out.println();
    }

    private static void testListarPorVehiculo() {
        System.out.println(" -PRUEBA: Rutas por Vehículo (CAM-123)- ");
        List<Ruta> res = irutas.rutasPorVehiculo("CAM-123"); 
        for (Ruta r : res) {
            System.out.println("Ruta " + r.getIdRuta() + " | Km: " + r.getKmRecorridos());
        }
        System.out.println();
    }

    private static void testListarPorDestino() {
        System.out.println(" -PRUEBA: Rutas por Destino (Madrid)- ");
        List<Ruta> res = irutas.rutasPorDestino("Madrid");
        for (Ruta r : res) {
            System.out.println("Ruta " + r.getIdRuta() + " | Fecha: " + r.getFecha());
        }
        System.out.println();
    }
    
    private static void testListarPorIntervaloFechas() {
        System.out.println(" -PRUEBA: Rutas en Octubre 2023- ");
        List<Ruta> res = irutas.rutasIntervaloFechas(LocalDate.of(2023, 10, 1), LocalDate.of(2023, 10, 31));
        for (Ruta r : res) {
            System.out.println("Ruta " + r.getIdRuta() + " | Fecha: " + r.getFecha());
        }
        System.out.println();
    }

    private static void testMapaKmPorVehiculo() {
        System.out.println(" -PRUEBA: Total Km por Matrícula- ");
        Map<String, Long> mapa = irutas.totalKmPorVehiculo();
        for (Map.Entry<String, Long> entry : mapa.entrySet()) {
            System.out.println("Matrícula: " + entry.getKey() + " \t-> Total: " + entry.getValue() + " km");
        }
        System.out.println();
    }

    private static void testMapaKmPorTipoVehiculo() {
        System.out.println(" -PRUEBA: Total Km por TIPO- ");
        Map<String, Long> mapa = irutas.totalKmPorTipoVehiculo();
        for (Map.Entry<String, Long> entry : mapa.entrySet()) {
            System.out.println("Tipo: " + entry.getKey() + " \t\t-> Total: " + entry.getValue() + " km");
        }
        System.out.println();
    }
}