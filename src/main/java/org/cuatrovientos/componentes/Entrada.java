package org.cuatrovientos.componentes;

import java.util.Scanner;

/*
 * PEDIR DATOS POR TECLADO. Todos los metodos VUELVEN A PREGUNTAR (y sacan un error) hasta que el dato es valido.
 * Asi el main nunca tiene un while + try/catch + parseInt: solo llama al metodo.
 *
 * Ejemplo:  int alumnos = Entrada.pedirNumeroPositivo("Cuantos alumnos hay? ");
 */
public class Entrada {

	private static final Scanner teclado = new Scanner(System.in);

	private Entrada() {
	}

	// USAR SI: el enunciado pide un texto (nombre, enunciado, asignatura). No acepta el texto vacio.
	public static String pedirTexto(String mensaje) {
		while (true) {
			System.out.print(mensaje);
			String texto = teclado.nextLine().trim();
			if (!texto.isEmpty()) {
				return texto;
			}
			Consola.error("No puede estar vacio.");
		}
	}

	// USAR SI: hay que pedir un numero entero cualquiera.
	public static int pedirNumero(String mensaje) {
		while (true) {
			String linea = pedirTexto(mensaje);
			try {
				return Integer.parseInt(linea);
			} catch (NumberFormatException e) {
				Consola.error("Tiene que ser un numero entero.");
			}
		}
	}

	// USAR SI: el numero tiene que ser mayor que 0 (numero de hilos, de alumnos, de preguntas...).
	public static int pedirNumeroPositivo(String mensaje) {
		while (true) {
			int numero = pedirNumero(mensaje);
			if (numero > 0) {
				return numero;
			}
			Consola.error("Tiene que ser mayor que 0.");
		}
	}

	// USAR SI: el numero tiene que estar entre un minimo y un maximo (los dos incluidos).
	public static int pedirNumeroEnRango(String mensaje, int minimo, int maximo) {
		while (true) {
			int numero = pedirNumero(mensaje);
			if (numero >= minimo && numero <= maximo) {
				return numero;
			}
			Consola.error("Tiene que estar entre " + minimo + " y " + maximo + ".");
		}
	}

	// USAR SI: hay que pedir un numero con decimales (nota, precio). Vale con coma o con punto.
	public static double pedirDecimal(String mensaje) {
		while (true) {
			String linea = pedirTexto(mensaje).replace(',', '.');
			try {
				return Double.parseDouble(linea);
			} catch (NumberFormatException e) {
				Consola.error("Tiene que ser un numero (por ejemplo 7.5).");
			}
		}
	}

	// USAR SI: hay que preguntar algo de si o no. Devuelve true para si.
	public static boolean pedirSiNo(String mensaje) {
		while (true) {
			String respuesta = pedirTexto(mensaje + " (s/n): ").toLowerCase();
			if (respuesta.equals("s") || respuesta.equals("si")) {
				return true;
			}
			if (respuesta.equals("n") || respuesta.equals("no")) {
				return false;
			}
			Consola.error("Responde s o n.");
		}
	}

	// USAR AL FINAL del programa: cierra el teclado.
	public static void cerrar() {
		teclado.close();
	}
}
