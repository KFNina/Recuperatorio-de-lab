package modelo;

import java.util.ArrayList;

public class Sucursal {
	ArrayList<Auto> autos = new ArrayList<>();
	
	public Auto autoMasVeloz() {
		double masveloz= 0;
		for(Auto p: autos) {
			if(masveloz < p.velocidadAuto()) {
				
			}
		}
	}
}
