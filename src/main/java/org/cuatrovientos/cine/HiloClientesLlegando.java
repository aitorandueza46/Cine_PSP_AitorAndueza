package org.cuatrovientos.cine;

import org.cuatrovientos.componentes.Aleatorio;

// Mete clientes en la cola: cada minuto llegan entre 10 y 15 (se cambia en Configuracion)
public class HiloClientesLlegando implements Runnable {
	// Un cliente llega a un cine y se pone en la cola
	private final Cola cola;
	private final Cine cine;

	public HiloClientesLlegando(Cola cola, Cine cine) {
		this.cola = cola;
		this.cine = cine;
	}

	@Override
	public void run() {
		try {
			while (true) {
				// cuántos clientes por minuto vienen ahora
				int clientesPorMinuto = Aleatorio.entre(Configuracion.MINIMO_CLIENTES_POR_MINUTO,Configuracion.MAXIMO_CLIENTES_POR_MINUTO);
				// segundos que pasan entre un cliente y otro
				int segundos = 60 / clientesPorMinuto;
				
				Thread.sleep(segundos * Configuracion.MS_POR_SEGUNDO);
				llegaCliente();
			}
		} catch (InterruptedException e) {
			// empieza la peli, el hilo acaba
			return;
		}
	}

	// Llega un cliente y se pone en la cola
	private void llegaCliente() {
		cine.registrarCliente();
		cola.anadirCliente();
	}
}
