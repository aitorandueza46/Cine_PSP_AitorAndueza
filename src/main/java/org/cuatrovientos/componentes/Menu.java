package org.cuatrovientos.componentes;

/*
 * MENUS YA HECHOS. Muestran las opciones numeradas, piden la opcion, validan y devuelven la elegida.
 *
 * VERSION 1 (con textos):
 *    int opcion = Menu.elegir("MENU", new String[] { "Ver estado", "Salir" });     // 1 o 2
 *
 * VERSION 2 (con un enum, la que recomienda el profe):
 *    enum Accion { VER_ESTADO, ALIMENTAR, SALIR }
 *    Accion accion = Menu.elegir("ACCIONES", Accion.class);
 *    El menu sale solo del enum: si anades o quitas constantes, el menu cambia solo.
 *    (Los nombres se muestran bonitos: VER_ESTADO -> "Ver estado")
 *
 * La version 2 tambien sirve para pedir "el tipo de..." (tipo de alumno, de pregunta...).
 */
public class Menu {

	private Menu() {
	}

	// VERSION 1. Devuelve el numero elegido: de 1 a opciones.length
	public static int elegir(String titulo, String[] opciones) {
		mostrar(titulo, opciones);
		return Entrada.pedirNumeroEnRango("Opcion: ", 1, opciones.length);
	}

	// VERSION 2. Devuelve la constante del enum elegida.
	public static <T extends Enum<T>> T elegir(String titulo, Class<T> tipoEnum) {
		T[] constantes = tipoEnum.getEnumConstants();
		String[] textos = new String[constantes.length];
		for (int i = 0; i < constantes.length; i++) {
			textos[i] = bonito(constantes[i].name());
		}
		int numero = elegir(titulo, textos);
		return constantes[numero - 1];
	}

	// Solo muestra el menu, sin pedir nada.
	public static void mostrar(String titulo, String[] opciones) {
		Consola.vacia();
		Consola.info("--- " + titulo + " ---");
		for (int i = 0; i < opciones.length; i++) {
			Consola.info((i + 1) + ". " + opciones[i]);
		}
	}

	// VER_ESTADO -> "Ver estado"
	private static String bonito(String nombreDelEnum) {
		String texto = nombreDelEnum.replace('_', ' ').toLowerCase();
		return texto.substring(0, 1).toUpperCase() + texto.substring(1);
	}
}
