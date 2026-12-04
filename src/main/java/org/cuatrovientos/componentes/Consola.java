package org.cuatrovientos.componentes;

/*
 * SALIDA POR PANTALLA con un formato unico.
 * USAR SIEMPRE que haya que escribir algo: asi todos los mensajes se ven igual y el codigo queda limpio.
 */
public class Consola {

	private Consola() {
	}

	// USAR SI: empieza una zona nueva del programa (RESULTADOS, MENU...)
	public static void titulo(String texto) {
		System.out.println();
		System.out.println("=== " + texto + " ===");
	}

	// USAR SI: hay que contar algo al usuario
	public static void info(String texto) {
		System.out.println(texto);
	}

	// USAR SI: el usuario ha hecho algo mal
	public static void error(String texto) {
		System.out.println("ERROR: " + texto);
	}

	public static void linea() {
		System.out.println("----------------------------------------");
	}

	public static void vacia() {
		System.out.println();
	}
}
