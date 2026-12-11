package modelo;

public final class Motor extends Pieza {
	
	private int cantPistones;
	private TipoEficiencia tipo;
	private float eficienciaOTTO;
	private double potenciaMax;
	
	public Motor(String nombre, int valorPesos, int cantPistones, TipoEficiencia tipo, float eficienciaOTTO,
			double potenciaMax) {
		super(nombre, valorPesos);
		this.cantPistones = cantPistones;
		this.tipo = tipo;
		this.eficienciaOTTO = eficienciaOTTO;
		this.potenciaMax = obtenerPMG();
	}
	
	public double obtenerPMG() {
		return tipo.getMultiplicador() * 500;
	}
	
	public void admision() {
		System.out.println("admision");
	}
	
	public void compresion() {
		System.out.println("compresion");
	}
	
	public void combustion() {
		System.out.println("combustion");
	}
	
	public void escape() {
		System.out.println("escape");
	}

	public float getEficienciaOTTO() {
		return eficienciaOTTO;
	}

	public TipoEficiencia getTipo() {
		return tipo;
	}

	public double getPotenciaMax() {
		return potenciaMax;
	}
	

}
