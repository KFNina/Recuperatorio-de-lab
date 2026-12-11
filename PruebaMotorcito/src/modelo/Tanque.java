package modelo;

public final class Tanque extends Pieza{
	
	private int capacidadMax;
	private int nivCarga;
	

	public Tanque(String nombre, int valorPesos, int capacidadMax, int nivCarga) {
		super(nombre, valorPesos);
		this.capacidadMax = capacidadMax;
		this.nivCarga = nivCarga;
	}
	
	public void consumir(int cant) {
		nivCarga = nivCarga - cant;
		
		if(nivCarga <= 0) {
			System.out.println("Ya no tienes combustible");
			nivCarga =0;
		}
	}

	public int getNivCarga() {
		return capacidadMax;
	}
	public void setNivCarga(int nivCarga) {
		this.nivCarga = nivCarga;
	}

	public int getCapacidadMax() {
		return capacidadMax;
	}

	public void setNivCargaEncendido(int cant) {
		this.nivCarga =  nivCarga - cant;
	}
	
	public void setNivCargaRecarga(int cant) {
		this.nivCarga =  nivCarga + cant;
	}
	
	
}
