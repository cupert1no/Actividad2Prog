package act2.logica;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import act2.beans.Furgoneta;
import act2.beans.Camion;
import act2.beans.Ruta;

public class GestionRutas implements InterfaceGestionRutas {
	
    private List<Ruta> rutas;

    
    
    
    
    public GestionRutas() {
        this.rutas = new ArrayList<>();
    }

    @Override
    public void addRuta(Ruta ruta) {
    	this.rutas.add(ruta);
    }
    
    @Override
    public void eliminarRuta(Ruta ruta) {
    	this.rutas.remove(ruta);
    }
    
    @Override
    public void eliminarRuta(int idRuta) {
    	this.rutas.removeIf(r -> r.getIdRuta() == idRuta);
    }
    
    @Override
    public List<Ruta> rutasPorEmpleado(String dni) {
        return rutas.stream()
                .filter(r -> r.getEmpleado().getDni().equalsIgnoreCase(dni))
                .collect(Collectors.toList());
    }

    @Override
    public List<Ruta> rutasPorVehiculo(String matricula) {
        return rutas.stream()
                .filter(r -> r.getVehiculoUsado().getMatricula().equalsIgnoreCase(matricula))
                .collect(Collectors.toList());
    }

    @Override
    public List<Ruta> rutasPorDestino(String destino) {
        return rutas.stream()
                .filter(r -> r.getDestino().equalsIgnoreCase(destino))
                .collect(Collectors.toList());
    }

    @Override
    public List<Ruta> rutasIntervaloFechas(LocalDate inicio, LocalDate fin) {
        return rutas.stream()
                .filter(r -> !r.getFecha().isBefore(inicio) && !r.getFecha().isAfter(fin))
                .collect(Collectors.toList());
    }

    @Override
    public Map<String, Long> totalKmPorVehiculo() {
        return rutas.stream()
                .collect(Collectors.groupingBy(
                    r -> r.getVehiculoUsado().getMatricula(), 
                    Collectors.summingLong(r -> (long) r.getKmRecorridos())
                ));
    }

    @Override
    public Map<String, Long> totalKmPorTipoVehiculo() {
        return rutas.stream()
                .collect(Collectors.groupingBy(
                    r -> {
                        if (r.getVehiculoUsado() instanceof Camion) {
                            return "CAMION";
                        } else {
                            return "FURGONETA";
                        }
                    },
                    Collectors.summingLong(r -> (long) r.getKmRecorridos()) 
                ));
    }

	
} // Fin de clase
