package org.cuatrovientos.cine;

import java.util.concurrent.atomic.AtomicInteger;

// La cola de la taquilla: solo sabe cuántos clientes hay en la cola y solo tiene dos funciones: que se meta un cliente y que salga un cliente.
public class Cola {
	// He decidido que los clientes no sean una clase, ya que no necesitamos identificarlos con nada y no tienen ninguna propiedad
	// He usado AtomicInteger para que los hilos no tengan problemas modificándolo
	private final AtomicInteger clientes = new AtomicInteger(0);

	public int getClientes() {
		return clientes.get();
	}

	// Mete un cliente
	public void anadirCliente() {
		clientes.incrementAndGet();
	}

	// Saca un cliente. Devuelve false si no hay nadie
	// (Lo llaman varias taquillas a la vez: compareAndSet solo cambia el valor si nadie lo ha tocado, gracias a que es atómico)
	public boolean quitarCliente() {
		int actual = clientes.get();
		while (actual > 0) {
			if (clientes.compareAndSet(actual, actual - 1)) {
				return true;
			}
			actual = clientes.get();
		}
		return false;
	}
}
