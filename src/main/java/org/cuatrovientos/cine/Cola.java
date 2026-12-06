package org.cuatrovientos.cine;

import java.util.concurrent.atomic.AtomicInteger;

// Una cola de la taquilla: solo sabe cuántos clientes hay en la cola y solo tiene dos funciones: que se meta un cliente y que salga un cliente.
public class Cola {
	// He decidido que los clientes no sean una clase, ya que no necesitamos identificarlos con nada y no tienen ninguna propiedad
	// He usado AtomicInteger para que los hilos no tengan problemas modificándolo
	private final AtomicInteger clientes = new AtomicInteger(0);
	private final int maximo;

	public Cola(int maximo) {
		this.maximo = maximo;
	}

	public int getClientes() {
		return clientes.get();
	}

	// Mete un cliente. Devuelve false si la cola está llena
	// (Solo lo llama el hilo de los clientes, así que nadie mete a la vez)
	public boolean anadirCliente() {
		if (clientes.get() >= maximo) {
			return false;
		}
		clientes.incrementAndGet();
		return true;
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
