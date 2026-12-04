package org.cuatrovientos.componentes;

/*
 * TODO LO DE HILOS que se repite en los examenes. Ningun metodo lanza InterruptedException:
 * lo gestionan aqui dentro, asi el main no necesita "throws" ni try/catch.
 *
 * Esquema de un main limpio:
 *    Alumno[] alumnos = ...;                       // cada Alumno implements Runnable
 *    Thread[] hilos = Hilos.crear(alumnos);        // 1. crear
 *    Hilos.iniciar(hilos);                         // 2. iniciar (elige UNO de los iniciadores)
 *    ...                                           // 3. controlar
 *    Hilos.esperar(hilos);                         // 4. esperar ANTES de leer los resultados
 */
public class Hilos {

	private Hilos() {
	}

	// =====================================================================
	// CREAR
	// =====================================================================

	// USAR SIEMPRE: crea un hilo por cada Runnable. Les pone nombre: Hilo-1, Hilo-2...
	// Un array de objetos que implementan Runnable (Alumno[], Corredor[]...) vale directamente.
	public static Thread[] crear(Runnable[] tareas) {
		Thread[] hilos = new Thread[tareas.length];
		for (int i = 0; i < tareas.length; i++) {
			hilos[i] = new Thread(tareas[i], "Hilo-" + (i + 1));
		}
		return hilos;
	}

	// =====================================================================
	// INICIAR (elige UNO)
	// =====================================================================

	// USAR SI: "lanza X hilos" / "todos a la vez" / "en paralelo".
	public static void iniciar(Thread[] hilos) {
		for (Thread hilo : hilos) {
			hilo.start();
		}
	}

	// USAR SI: "cada X segundos sale un hilo nuevo" (siguen corriendo en paralelo).
	public static void iniciarEscalonado(Thread[] hilos, long pausaMs) {
		for (int i = 0; i < hilos.length; i++) {
			hilos[i].start();
			if (i < hilos.length - 1) {
				dormir(pausaMs);
			}
		}
	}

	// USAR SI: "de uno en uno" (el siguiente no sale hasta que acaba el anterior). Bloquea hasta el final.
	public static void iniciarUnoAUno(Thread[] hilos) {
		iniciarEnTandas(hilos, 1);
	}

	// USAR SI: "en grupos de X" (la tanda siguiente sale cuando acaba la anterior). Bloquea hasta el final.
	public static void iniciarEnTandas(Thread[] hilos, int tamanoTanda) {
		for (int desde = 0; desde < hilos.length; desde += tamanoTanda) {
			int hasta = Math.min(desde + tamanoTanda, hilos.length);
			for (int i = desde; i < hasta; i++) {
				hilos[i].start();
			}
			for (int i = desde; i < hasta; i++) {
				if (!esperarUno(hilos[i])) {
					return;
				}
			}
		}
	}

	// USAR SI: "solo hay N puestos / fogones / cajas": nunca hay mas de N hilos vivos. Bloquea hasta el final.
	public static void iniciarConMaximoVivos(Thread[] hilos, int maximo) {
		int siguiente = 0;
		while (siguiente < hilos.length || vivos(hilos) > 0) {
			if (siguiente < hilos.length && vivos(hilos) < maximo) {
				hilos[siguiente].start();
				siguiente++;
			} else {
				dormir(50);
			}
		}
	}

	// =====================================================================
	// ESPERAR / PARAR
	// =====================================================================

	// USAR SIEMPRE antes de leer los resultados de los hilos (el join de todos).
	public static void esperar(Thread[] hilos) {
		for (Thread hilo : hilos) {
			if (!esperarUno(hilo)) {
				return;
			}
		}
	}

	// USAR SI: "el main espera como mucho X ms en total y cancela lo que siga vivo".
	public static void esperarConPlazo(Thread[] hilos, long plazoMs) {
		long limite = System.currentTimeMillis() + plazoMs;
		for (Thread hilo : hilos) {
			long resto = limite - System.currentTimeMillis();
			if (resto > 0 && !esperarUno(hilo, resto)) {
				return;
			}
		}
		interrumpir(hilos);
		esperar(hilos);
	}

	// USAR SI: "para a todos" / "cancela". Los hilos tienen que terminar con return cuando les llega el interrupt
	// (Hilos.dormir ya lo avisa devolviendo false).
	public static void interrumpir(Thread[] hilos) {
		for (Thread hilo : hilos) {
			if (hilo.isAlive()) {
				hilo.interrupt();
			}
		}
	}

	// =====================================================================
	// CONSULTAR
	// =====================================================================

	// USAR SI: hay que saber cuantos hilos siguen trabajando.
	public static int vivos(Thread[] hilos) {
		int vivos = 0;
		for (Thread hilo : hilos) {
			if (hilo.isAlive()) {
				vivos++;
			}
		}
		return vivos;
	}

	public static boolean hayVivos(Thread[] hilos) {
		return vivos(hilos) > 0;
	}

	// =====================================================================
	// DORMIR (para usar DENTRO del run() de un hilo)
	// =====================================================================

	// USAR SIEMPRE en lugar de Thread.sleep: no hace falta try/catch.
	// Devuelve false si te han interrumpido: en ese caso el hilo tiene que terminar.
	//     if (!Hilos.dormir(500)) {
	//         return;
	//     }
	public static boolean dormir(long milisegundos) {
		try {
			Thread.sleep(milisegundos);
			return true;
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
			return false;
		}
	}

	// ---------------------------------------------------------------------
	// Ayudas privadas
	// ---------------------------------------------------------------------
	private static boolean esperarUno(Thread hilo) {
		try {
			hilo.join();
			return true;
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
			return false;
		}
	}

	private static boolean esperarUno(Thread hilo, long milisegundos) {
		try {
			hilo.join(milisegundos);
			return true;
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
			return false;
		}
	}
}
