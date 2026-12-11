package modelo;

public enum TipoEficiencia {
	DIESEL(2),
	ELECTRICO(1),
	NAFTA(0.7),
	GNC(0.5);
	
	double multiplicador;
	
	TipoEficiencia(double multiplicador){
		this.multiplicador = multiplicador;
	}

	public double getMultiplicador() {
		return multiplicador;
	}
}
