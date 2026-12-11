package org.cuatrovientos.componentes;

// Números al azar
public class Aleatorio {

	private Aleatorio() {
	}

	// número entre el mínimo y el máximo, los dos incluidos
	public static int entre(int minimo, int maximo) {
		return minimo + (int) (Math.random() * (maximo - minimo + 1));
	}
}
