package org.cuatrovientos.cine;

import org.cuatrovientos.componentes.Aleatorio;

// Quita clientes de las colas: tarda entre 20 y 30 segundos en vender cada entrada
public class HiloTaquilla implements Runnable {
	// Una taquilla está en un cine y puede tener varias colas
	private final Cola[] colas;
	private final Cine cine;

	public HiloTaquilla(Cola[] colas, Cine cine) {
		this.colas = colas;
		this.cine = cine;
	}

	@Override
	public void run() {
		try {
			while (true) {
				
				
				Cola cola = colaMasLarga();
				// si hay alguien en la cola y quedan asientos, se le vende
				if (cola.quitarCliente() && cine.reservarAsiento()) {
					vender();
				} else {
					// si no, vuelve a mirar en 1 segundo
					Thread.sleep(Configuracion.MS_POR_SEGUNDO);
				}
				
				
			}
			
		} catch (InterruptedException e) {
			// empieza la peli, el hilo acaba
			return;
		}
	}

	// tarda entre 20 y 30 segundos y apunta la venta
	private void vender() throws InterruptedException {
		int segundos = Aleatorio.entre(Configuracion.MINIMO_SEGUNDOS_VENTA, Configuracion.MAXIMO_SEGUNDOS_VENTA);
		Thread.sleep(segundos * Configuracion.MS_POR_SEGUNDO);
		cine.registrarVenta();
	}

	// busca la cola que tiene más clientes
	private Cola colaMasLarga() {
		Cola masLarga = colas[0];
		for (int i = 1; i < colas.length; i++) {
			if (colas[i].getClientes() > masLarga.getClientes()) {
				masLarga = colas[i];
			}
		}
		return masLarga;
	}
}
