package act2.beans;

import java.time.LocalDate;

public class Ruta {
	private int idRuta;
	private LocalDate fecha;
	private String origen;
	private String destino;
	
	private Vehiculo vehiculoUsado;
	private Empleado empleado;
	
	private double kmRecorridos;
	private double cargaTransportadaKg;
	
	
	public Ruta(int idRuta, LocalDate fecha, String origen, String destino, Vehiculo vehiculoUsado, Empleado empleado,
			double kmRecorridos, double cargaTransportadaKg) {
		super();
		this.idRuta = idRuta;
		this.fecha = fecha;
		this.origen = origen;
		this.destino = destino;
		this.vehiculoUsado = vehiculoUsado;
		this.empleado = empleado;
		this.kmRecorridos = kmRecorridos;
		this.cargaTransportadaKg = cargaTransportadaKg;
	}
	
	
	public boolean isCargaCorrecta() {
		if(this.vehiculoUsado instanceof Camion) {
			Camion c = (Camion) this.vehiculoUsado;
			return this.cargaTransportadaKg <= c.getCapacidadCargaKg();
		}
		return true;
	}
	
	public void modificarKilometrosYConsumoVehiculo() {
		this.vehiculoUsado.aumentarKilometraje(this.kmRecorridos);
		
	}
	
	public String getOrigenDestino() {
		return this.origen + "-" + this.destino +"-"+ this.kmRecorridos + " km";
	}
	
	public String tipoRuta(){
		if(this.kmRecorridos <=50) {
			return "Ruta Corta";
		}else if(this.kmRecorridos >50 && this.kmRecorridos<100) {
			return "Ruta Media";
		}else {
			return "Ruta Larga";
		}
	}
	
	public double calcularConsumoEstimado() {
		return (this.kmRecorridos * this.vehiculoUsado.getConsumoLitros100km()) / 100.0;
	}


	public int getIdRuta() {
		return idRuta;
	}


	public void setIdRuta(int idRuta) {
		this.idRuta = idRuta;
	}


	public LocalDate getFecha() {
		return fecha;
	}


	public void setFecha(LocalDate fecha) {
		this.fecha = fecha;
	}


	public String getOrigen() {
		return origen;
	}


	public void setOrigen(String origen) {
		this.origen = origen;
	}


	public String getDestino() {
		return destino;
	}


	public void setDestino(String destino) {
		this.destino = destino;
	}


	public Vehiculo getVehiculoUsado() {
		return vehiculoUsado;
	}


	public void setVehiculoUsado(Vehiculo vehiculoUsado) {
		this.vehiculoUsado = vehiculoUsado;
	}


	public Empleado getEmpleado() {
		return empleado;
	}


	public void setEmpleado(Empleado empleado) {
		this.empleado = empleado;
	}


	public double getKmRecorridos() {
		return kmRecorridos;
	}


	public void setKmRecorridos(double kmRecorridos) {
		this.kmRecorridos = kmRecorridos;
	}


	public double getCargaTransportadaKg() {
		return cargaTransportadaKg;
	}


	public void setCargaTransportadaKg(double cargaTransportadaKg) {
		this.cargaTransportadaKg = cargaTransportadaKg;
	}
	
	
}
