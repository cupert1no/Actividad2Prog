package act2.beans;

public class Furgoneta extends Vehiculo {
	
	private double volumenCargaM3;
	private double volumenOcupadoM3;

	public Furgoneta(String matricula, String marca, String modelo, double kilometrosTotales,
			double consumoLitros100km, double volumenCargaM3, double volumenOcupadoM3) {
		super(matricula, marca, modelo, kilometrosTotales, consumoLitros100km);
		
		this.volumenCargaM3 = volumenCargaM3;
		this.volumenOcupadoM3 = volumenOcupadoM3;
		
		
	}

	
	
	public double getVolumenCargaM3() {
		return volumenCargaM3;
	}



	public void setVolumenCargaM3(double volumenCargaM3) {
		this.volumenCargaM3 = volumenCargaM3;
	}



	public double getVolumenOcupadoM3() {
		return volumenOcupadoM3;
	}



	public void setVolumenOcupadoM3(double volumenOcupadoM3) {
		this.volumenOcupadoM3 = volumenOcupadoM3;
	}



	@Override
	public double cargaDisponible() {
		return this.volumenCargaM3 - this.volumenOcupadoM3;
	}

	@Override
    public double getPorcentajeCarga() {
        if (this.volumenCargaM3 == 0) return 0;
        return (this.volumenOcupadoM3 * 100.0) / this.volumenCargaM3;
    }


	@Override
	public boolean isLleno() {
		return this.volumenOcupadoM3 >= this.volumenCargaM3;
	}
		
}

