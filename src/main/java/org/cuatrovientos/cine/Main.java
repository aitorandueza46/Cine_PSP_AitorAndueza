package org.cuatrovientos.cine;

import org.cuatrovientos.componentes.Consola;
import org.cuatrovientos.componentes.Hilos;

public class Main {

	public static void main(String[] args) {
		Cola cola = new Cola();
		Cine cine = new Cine(Configuracion.ASIENTOS);
		Thread[] hilos = Hilos.crear(crearTareas(cola, cine));

		Hilos.iniciar(hilos);
		esperarHastaLaPelicula(cola, cine);
		Hilos.interrumpir(hilos);
		Hilos.esperar(hilos);

		cine.mostrarResultado();
	}

	private static Runnable[] crearTareas(Cola cola, Cine cine) {
		Runnable[] tareas = new Runnable[Configuracion.TAQUILLAS + 1];
		tareas[0] = new HiloClientesLlegando(cola, cine);
		for (int i = 1; i <= Configuracion.TAQUILLAS; i++) {
			tareas[i] = new HiloTaquilla(cola, cine);
		}
		return tareas;
	}

	// espera los 30 minutos y cada minuto muestra cómo va
	private static void esperarHastaLaPelicula(Cola cola, Cine cine) {
		for (int minuto = 1; minuto <= Configuracion.MINUTOS_ANTES; minuto++) {
			Hilos.dormir(60 * Configuracion.MS_POR_SEGUNDO);
			Consola.info("--- Minuto " + minuto + " ---");
			estado(cola, cine);
		}
	}

	// muestra los clientes de la cola y las entradas vendidas
	private static void estado(Cola cola, Cine cine) {
		Consola.info("Cola: " + cola.getClientes() + " clientes");
		Consola.info("Entradas vendidas: " + cine.getVendidas());
	}
}
