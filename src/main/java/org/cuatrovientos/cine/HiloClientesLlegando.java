package org.cuatrovientos.cine;

import org.cuatrovientos.componentes.Aleatorio;

// Mete clientes en las colas: cada minuto llegan entre 10 y 15 (se cambia en Configuracion)
public class HiloClientesLlegando implements Runnable {
	// Un cliente llega a un cine donde hay o puede haber varias colas
	private final Cola[] colas;
	private final Cine cine;

	public HiloClientesLlegando(Cola[] colas, Cine cine) {
		this.colas = colas;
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

	// Se pone en la cola más corta. Si la cola más corta está llena se va, porque todas están ocupadas
	private void llegaCliente() {
		Cola masCorta = colas[0];
		
		for (int i = 1; i < colas.length; i++) {
			if (colas[i].getClientes() < masCorta.getClientes()) {
				masCorta = colas[i];
			}
		}
		
		cine.registrarCliente();
		masCorta.anadirCliente();
	}
}
