package act2.logica;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import act2.beans.Ruta;

public interface InterfaceGestionRutas {
	
    public void addRuta(Ruta ruta);
    
    public void eliminarRuta(Ruta ruta);
    
    public void eliminarRuta(int idRuta);
    
  
    
    
    
    public List<Ruta> rutasPorEmpleado(String dni);
    
    public List<Ruta> rutasPorVehiculo(String matricula);
    
    public List<Ruta> rutasPorDestino(String destino);
    
    public List<Ruta> rutasIntervaloFechas(LocalDate inicio, LocalDate fin);
    
    public Map<String, Long> totalKmPorTipoVehiculo();

	Map<String, Long> totalKmPorVehiculo();

}
