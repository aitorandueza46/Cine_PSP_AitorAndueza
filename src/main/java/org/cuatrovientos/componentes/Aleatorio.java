package org.cuatrovientos.componentes;

/*
 * NUMEROS AL AZAR. Evita escribir cada vez "min + (int) (Math.random() * (max - min + 1))".
 */
public class Aleatorio {

	private Aleatorio() {
	}

	// USAR SI: "entre 1 y 20 paginas" / "entre 30 y 60 segundos". Los dos extremos estan incluidos.
	public static int entre(int minimo, int maximo) {
		return minimo + (int) (Math.random() * (maximo - minimo + 1));
	}

	// USAR SI: hace falta un decimal al azar entre dos valores.
	public static double entre(double minimo, double maximo) {
		return minimo + Math.random() * (maximo - minimo);
	}

	// USAR SI: "el 80 % de las veces sale bien" -> Aleatorio.probabilidad(0.8)
	// Devuelve true con esa probabilidad (0 = nunca, 1 = siempre).
	public static boolean probabilidad(double probabilidad) {
		return Math.random() < probabilidad;
	}
}
