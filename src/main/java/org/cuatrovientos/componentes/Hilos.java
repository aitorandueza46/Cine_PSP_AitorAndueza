package org.cuatrovientos.componentes;

// Lo que se hace siempre con los hilos
public class Hilos {

	private Hilos() {
	}

	// crea un hilo por cada Runnable
	public static Thread[] crear(Runnable[] tareas) {
		Thread[] hilos = new Thread[tareas.length];
		for (int i = 0; i < tareas.length; i++) {
			hilos[i] = new Thread(tareas[i], "Hilo-" + (i + 1));
		}
		return hilos;
	}

	// los arranca todos a la vez
	public static void iniciar(Thread[] hilos) {
		for (Thread hilo : hilos) {
			hilo.start();
		}
	}

	// interrumpe a los que sigan vivos
	public static void interrumpir(Thread[] hilos) {
		for (Thread hilo : hilos) {
			if (hilo.isAlive()) {
				hilo.interrupt();
			}
		}
	}

	// espera a que acaben todos (join)
	public static void esperar(Thread[] hilos) {
		try {
			for (Thread hilo : hilos) {
				hilo.join();
			}
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}
	}

	// sleep sin tener que poner try/catch fuera
	public static void dormir(long milisegundos) {
		try {
			Thread.sleep(milisegundos);
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}
	}
}
