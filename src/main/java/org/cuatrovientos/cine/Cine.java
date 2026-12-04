package org.cuatrovientos.cine;

import java.util.concurrent.atomic.AtomicInteger;

import org.cuatrovientos.componentes.Consola;

// Los números del cine: básicamente sirve solo para guardar datos de asientos, clientes que han llegado y entradas vendidas. Se crea un solo cine
public class Cine {

	private final int asientos;
	private final long apertura = System.currentTimeMillis();
	private final AtomicInteger asientosLibres;
	// AtomicInteger porque los modifican varios hilos a la vez; solo sirven para verlos al final
	private final AtomicInteger clientes = new AtomicInteger(0);
	private final AtomicInteger vendidas = new AtomicInteger(0);
	private final AtomicInteger segundoUltimaVenta = new AtomicInteger(0);

	public Cine(int asientos) {
		this.asientos = asientos;
		this.asientosLibres = new AtomicInteger(asientos);
	}

	public int getVendidas() {
		return vendidas.get();
	}

	public void registrarCliente() {
		clientes.incrementAndGet();
	}

	// Aparta un asiento. Devuelve false si ya no quedan
	public boolean reservarAsiento() {
		if (asientosLibres.decrementAndGet() < 0) {
			asientosLibres.incrementAndGet();
			return false;
		}
		return true;
	}

	public void registrarVenta() {
		vendidas.incrementAndGet();
		segundoUltimaVenta.set((int) ((System.currentTimeMillis() - apertura) / Configuracion.MS_POR_SEGUNDO));
	}

	public void mostrarResultado() {
		int vistas = vendidas.get();
		int segundo = segundoUltimaVenta.get();
		Consola.titulo("RESULTADO");
		Consola.info("Vieron la película: " + vistas);
		Consola.info("Se quedaron sin entrada: " + (clientes.get() - vistas));
		Consola.info("Asientos vacíos: " + (asientos - vistas));
		Consola.info("La última entrada se vendió a los " + (segundo / 60) + " min " + (segundo % 60) + " s de abrir");
	}
}
