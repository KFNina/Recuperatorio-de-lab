package modelo;

import java.util.ArrayList;

public class Auto {
	
	private String nombreCom;
	private float valorIntrinseco;
	private float valorComercial;
	private int distanciaRecorrida;
	private int peso;
	private ArrayList<Pieza> piezas;
	
	public Auto(String nombreCom, float valorIntrinseco, float valorComercial, int distanciaRecorrida, int peso, ArrayList<Pieza> piezas) {
		this.nombreCom = nombreCom;
		this.valorIntrinseco = valorIntrinseco;
		this.valorComercial = valorComercial;
		this.distanciaRecorrida = distanciaRecorrida;
		this.peso = peso;
		this.piezas = piezas;
	}
	
	public void moverse(int cantRecorrida) {
		distanciaRecorrida =+ cantRecorrida;
	}
	
	public void tocarBocina() {
		System.out.println("ahhhhhhhhhh");
	}
	
	public void encendido() {
		Motor a = encontrarMotor();
		Tanque b = encontrarTanque();
		int consume = (int) (a.getEficienciaOTTO()*5);
		b.setNivCargaEncendido(consume);
	}
	
	public void recargarse(int cant, String tipoCombustible) {
		Motor a = encontrarMotor();
		Tanque b = encontrarTanque();
		
		boolean mot = false;
		boolean tan = false;
		
		if(a.getTipo().name().equals(tipoCombustible)) {
			System.out.println("Este no es el tipo de Combustible");
			mot = true;
		}
		if((b.getNivCarga() + cant) > b.getCapacidadMax()) {
			System.out.println("Se esta desbordando");
			tan = true;
		}
		
		
		if(mot == false && tan == false) {
			b.setNivCargaRecarga(cant);
		}else if(mot == false && tan == true) {
			b.setNivCarga(b.getCapacidadMax());
		}
	}
	
	public ArrayList<Pieza> getPiezas(){
		return piezas;
	}
	
	public Motor encontrarMotor() {
		Motor a = null;
		for(Pieza p: piezas) {
			if(p instanceof Motor) {
				a = (Motor) p;
			}
		}
		return a;
	}
	
	public Tanque encontrarTanque() {
		Tanque a = null;
		for(Pieza p: piezas) {
			if(p instanceof Tanque) {
				a = (Tanque) p;
			}
		}
		return a;
	}
	
	public double velocidadAuto() {
		Motor a = encontrarMotor();
		
		return a.getPotenciaMax()/peso;
	}
}
