package act2.pruebas;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import act2.beans.Camion;
import act2.beans.Furgoneta;
import act2.beans.Vehiculo;

public class TestHerencia {

    // Atributos estáticos [Source: 82, 83]
    private static List<Vehiculo> vehiculos;
    private static Scanner leer;

    public static void main(String[] args) {
        // Inicialización de atributos
        vehiculos = new ArrayList<>();
        leer = new Scanner(System.in);

        // Ejecución de los pasos solicitados en el enunciado
        cargarVehiculos();              // [Source: 85]
        listarVehiculos();              // [Source: 86]
        mostrarDatosEspecificos();      // [Source: 87]
        mostrarCargaDisponible();       // [Source: 88]
    }

    /**
     * Crea una lista de vehículos de distintos tipos, varias furgonetas y varios camiones.
     * [Source: 85]
     */
    private static void cargarVehiculos() {
        System.out.println("--- CARGANDO VEHÍCULOS ---");
        
        // Constructor Camion: matricula, marca, modelo, kmTotales, consumo, capCarga, cargaOcupada, ejes
        Camion c1 = new Camion("1111-AAA", "Volvo", "FH16", 50000, 30.0, 25000, 20000, 4);
        Camion c2 = new Camion("2222-BBB", "Scania", "S500", 120000, 28.5, 24000, 5000, 4);
        
        // Constructor Furgoneta: matricula, marca, modelo, kmTotales, consumo, volCarga, volOcupado
        Furgoneta f1 = new Furgoneta("3333-CCC", "Ford", "Transit", 15000, 9.5, 10.0, 5.0);
        Furgoneta f2 = new Furgoneta("4444-DDD", "Mercedes", "Vito", 30000, 10.2, 12.0, 11.0); // Casi llena

        vehiculos.add(c1);
        vehiculos.add(c2);
        vehiculos.add(f1);
        vehiculos.add(f2);
        
        System.out.println("Vehículos cargados correctamente.\n");
    }

    /**
     * Listar todos los vehículos.
     * [Source: 86]
     */
    private static void listarVehiculos() {
        System.out.println("--- LISTADO GENERAL DE VEHÍCULOS ---");
        for (Vehiculo v : vehiculos) {
            // Aquí usamos los métodos de la clase padre Vehiculo
            System.out.println("Vehículo: " + v.getMarca() + " " + v.getModelo() + 
                               " [" + v.getMatricula() + "]");
        }
        System.out.println();
    }

    /**
     * Dependiendo de la instancia del objeto, mostrar la cargaEnKg si es un camión, 
     * o el volumenCargaM3, si es una furgoneta.
     * [Source: 87]
     */
    private static void mostrarDatosEspecificos() {
        System.out.println("--- DATOS ESPECÍFICOS (Downcasting) ---");
        
        for (Vehiculo v : vehiculos) {
            System.out.print("Matrícula " + v.getMatricula() + ": ");

            // Uso de instanceof para determinar el tipo real del objeto
            if (v instanceof Camion) {
                Camion c = (Camion) v; // Casting explicito
                System.out.println("Es un CAMIÓN -> Capacidad Carga: " + c.getCapacidadCargaKg() + " Kg");
            } 
            else if (v instanceof Furgoneta) {
                Furgoneta f = (Furgoneta) v; // Casting explicito
                System.out.println("Es una FURGONETA -> Volumen Carga: " + f.getVolumenCargaM3() + " m3");
            }
        }
        System.out.println();
    }

    /**
     * Mostrar la cargaDisponible de cada vehículo.
     * [Source: 88]
     */
    private static void mostrarCargaDisponible() {
        System.out.println("--- CARGA DISPONIBLE (Polimorfismo) ---");
        
        for (Vehiculo v : vehiculos) {
            // No necesitamos if/else ni casting. Java sabe qué método ejecutar
            // gracias al polimorfismo del método abstracto cargaDisponible()
            double disponible = v.cargaDisponible();
            
            System.out.println("Vehículo " + v.getMatricula() + 
                               " (" + v.getClass().getSimpleName() + ")" +
                               " -> Disponible: " + disponible);
        }
        System.out.println();
    }
}