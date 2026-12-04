package org.cuatrovientos.componentes;

/*
 * CALCULOS SOBRE UN ARRAY DE NUMEROS: suma, media, maximo, minimo y ordenar (sin Comparator ni sort).
 *
 * COMO SE USA CON TUS OBJETOS: sacas el dato a un array de numeros y le preguntas "en que posicion esta el maximo?".
 * Con esa posicion eliges el objeto:
 *
 *    double[] notas = new double[alumnos.length];
 *    for (int i = 0; i < alumnos.length; i++) {
 *        notas[i] = alumnos[i].getNota();
 *    }
 *    Alumno mejor = alumnos[Estadisticas.indiceMaximo(notas)];
 *    double media = Estadisticas.media(notas);
 */
public class Estadisticas {

	private Estadisticas() {
	}

	public static double suma(double[] valores) {
		double suma = 0;
		for (double valor : valores) {
			suma = suma + valor;
		}
		return suma;
	}

	// USAR SI: "la nota media / el tiempo medio". Con el array vacio devuelve 0.
	public static double media(double[] valores) {
		if (valores.length == 0) {
			return 0;
		}
		return suma(valores) / valores.length;
	}

	// USAR SI: "quien tiene mas / quien tardo mas". En un empate devuelve el primero. Array vacio: -1.
	public static int indiceMaximo(double[] valores) {
		if (valores.length == 0) {
			return -1;
		}
		int indice = 0;
		for (int i = 1; i < valores.length; i++) {
			if (valores[i] > valores[indice]) {
				indice = i;
			}
		}
		return indice;
	}

	// USAR SI: "quien tiene menos / quien fue mas rapido". En un empate devuelve el primero. Array vacio: -1.
	public static int indiceMinimo(double[] valores) {
		if (valores.length == 0) {
			return -1;
		}
		int indice = 0;
		for (int i = 1; i < valores.length; i++) {
			if (valores[i] < valores[indice]) {
				indice = i;
			}
		}
		return indice;
	}

	public static double maximo(double[] valores) {
		return valores[indiceMaximo(valores)];
	}

	public static double minimo(double[] valores) {
		return valores[indiceMinimo(valores)];
	}

	// USAR SI: "muestralos ordenados de mayor a menor / de menor a mayor".
	// NO ordena el array: devuelve las POSICIONES en orden. Asi puedes mostrar tus objetos ordenados:
	//
	//    int[] orden = Estadisticas.indicesOrdenados(notas, false);    // false = de mayor a menor
	//    for (int i = 0; i < orden.length; i++) {
	//        System.out.println((i + 1) + ". " + alumnos[orden[i]].getNombre());
	//    }
	public static int[] indicesOrdenados(double[] valores, boolean ascendente) {
		int[] indices = new int[valores.length];
		for (int i = 0; i < indices.length; i++) {
			indices[i] = i;
		}
		for (int i = 0; i < indices.length - 1; i++) {
			for (int j = 0; j < indices.length - 1 - i; j++) {
				double actual = valores[indices[j]];
				double siguiente = valores[indices[j + 1]];
				boolean intercambiar = ascendente ? actual > siguiente : actual < siguiente;
				if (intercambiar) {
					int aux = indices[j];
					indices[j] = indices[j + 1];
					indices[j + 1] = aux;
				}
			}
		}
		return indices;
	}
}
