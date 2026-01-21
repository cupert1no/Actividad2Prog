package act2.beans;

public class Camion extends Vehiculo{
	private double capacidadCargaKg;
	private double cargaOcupadaKg;
	private int numeroEjes;
	
	
	public Camion(String matricula, String marca, String modelo, double kilometrosTotales, double consumoLitros100km,
	              double capacidadCargaKg, double cargaOcupadaKg, int numeroEjes) {
	
	    super(matricula, marca, modelo, kilometrosTotales, consumoLitros100km);
	   
	    this.capacidadCargaKg = capacidadCargaKg;
	    this.cargaOcupadaKg = cargaOcupadaKg;
	    this.numeroEjes = numeroEjes;
	}

	
	public double getCapacidadCargaKg() {
		return capacidadCargaKg;
	}

	public void setCapacidadCargaKg(double capacidadCargaKg) {
		this.capacidadCargaKg = capacidadCargaKg;
	}

	public double getCargaOcupadaKg() {
		return cargaOcupadaKg;
	}

	public void setCargaOcupadaKg(double cargaOcupadaKg) {
		this.cargaOcupadaKg = cargaOcupadaKg;
	}

	public int getNumeroEjes() {
		return numeroEjes;
	}

	public void setNumeroEjes(int numeroEjes) {
		this.numeroEjes = numeroEjes;
	}


	@Override
	public double cargaDisponible() {
		return this.capacidadCargaKg - this.cargaOcupadaKg;
	}


	@Override
    public double getPorcentajeCarga() {
        if (this.capacidadCargaKg == 0) return 0;
        return (this.cargaOcupadaKg * 100.0) / this.capacidadCargaKg;
    }


	@Override
	public boolean isLleno() {
		return this.cargaOcupadaKg >= this.capacidadCargaKg;
	}
		
	
	
	
	
} // Fin de la clase
