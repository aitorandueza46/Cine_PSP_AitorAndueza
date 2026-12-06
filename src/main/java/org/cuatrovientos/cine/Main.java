package org.cuatrovientos.cine;

import org.cuatrovientos.componentes.Consola;
import org.cuatrovientos.componentes.Hilos;

public class Main {

	
	
	public static void main(String[] args) {
		Cola[] colas = crearColas();
		Cine cine = new Cine(Configuracion.ASIENTOS);
		Thread[] hilos = Hilos.crear(crearTareas(colas, cine));

		Hilos.iniciar(hilos);
		esperarHastaLaPelicula(colas, cine);
		Hilos.interrumpir(hilos);
		Hilos.esperar(hilos);

		cine.mostrarResultado();
	}

	
	
	
	
	
	
	
	
	private static Cola[] crearColas() {
		Cola[] colas = new Cola[Configuracion.COLAS];
		for (int i = 0; i < colas.length; i++) {
			colas[i] = new Cola(Configuracion.MAXIMO_POR_COLA);
		}
		return colas;
	}

	
	
	
	
	
	
	private static Runnable[] crearTareas(Cola[] colas, Cine cine) {
		Runnable[] tareas = new Runnable[Configuracion.TAQUILLAS + 1];
		tareas[0] = new HiloClientesLlegando(colas, cine);
		for (int i = 1; i <= Configuracion.TAQUILLAS; i++) {
			tareas[i] = new HiloTaquilla(colas, cine);
		}
		return tareas;
	}

	
	
	
	
	
	
	// espera los 30 minutos y cada minuto muestra cómo va
	private static void esperarHastaLaPelicula(Cola[] colas, Cine cine) {
		for (int minuto = 1; minuto <= Configuracion.MINUTOS_ANTES; minuto++) {
			Hilos.dormir(60 * Configuracion.MS_POR_SEGUNDO);
			Consola.info("--- Minuto " + minuto + " ---");
			estado(colas, cine);
		}
	}

	
	
	
	
	
	
	
	
	// muestra los clientes de cada cola y las entradas vendidas
	private static void estado(Cola[] colas, Cine cine) {
		for (int i = 0; i < colas.length; i++) {
			Consola.info("Cola " + (i + 1) + ": " + colas[i].getClientes() + " clientes");
		}
		Consola.info("Entradas vendidas: " + cine.getVendidas());
	}
}
