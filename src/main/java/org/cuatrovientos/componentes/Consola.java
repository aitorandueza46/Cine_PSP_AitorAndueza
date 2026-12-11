package org.cuatrovientos.componentes;

// Todo lo que se escribe por pantalla
public class Consola {

	private Consola() {
	}

	// título de una parte nueva
	public static void titulo(String texto) {
		System.out.println();
		System.out.println("=== " + texto + " ===");
	}

	// una línea normal
	public static void info(String texto) {
		System.out.println(texto);
	}
}
