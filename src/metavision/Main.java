package metavision;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		GestorListaAgentes gestor = new GestorListaAgentes();
		try (Scanner sc = new Scanner(System.in)) {
			int opcion = 0;

			do {
				imprimirMenu();
				opcion = pedirOpcionValida(sc);
				switch (opcion) {

				case 1:
					anadirAgente(sc, gestor);
					break;

				case 2:
					eliminarAgente(sc, gestor);
					break;

				case 3:
					mostrarRanking(gestor);
					break;

				case 4:
					verInversionTotal(gestor);
					break;

				case 5:
					modificarRolAgente(sc, gestor);
					break;

				case 6:
					modificarPrecioContrato(sc, gestor);
					break;

				case 7:
					anadirPuntosCombate(sc, gestor);
					break;

				case 8:
					System.out.println("\nSaliendo del gestor...");
					break;

				default:
					System.out.println("\nOpción no válida.");
					break;
				}
			} while (opcion != 8);
		}

	}

	/**
	 * Método que imprime por pantalla el menú del programa.
	 */
	public static void imprimirMenu() {
		System.out.println("\n--- GESTOR DE AGENTES ---");
		System.out.println("1. Añadir agente");
		System.out.println("2. Eliminar agente");
		System.out.println("3. Mostrar ranking");
		System.out.println("4. Ver inversión total");
		System.out.println("5. Modificar rol de un agente");
		System.out.println("6. Modificar precio de contrato");
		System.out.println("7. Añadir puntos de combate");
		System.out.println("8. Salir");
	}

	/**
	 * Pide un int válido, comprueba que no sea menor que 0 ni una letra.
	 * 
	 * @param sc      Scanner utilizado.
	 * @param mensaje Mensaje que imprimirá al usuario.
	 * @return Devuelve el número entero válido.
	 */
	public static int pedirIntValido(Scanner sc, String mensaje) {
		boolean esIntValido = false;
		int intValido = 0;
		do {
			try {
				System.out.println(mensaje);
				intValido = Integer.parseInt(sc.nextLine());

				if (intValido < 0)
					throw new IllegalArgumentException("El número no puede ser negativo.");
				esIntValido = true;
			} catch (NumberFormatException e) {
				System.out.println("\nError, debes introducir un número entero válido (Sin letras).");
			} catch (IllegalArgumentException e) {
				System.out.println("\nError:" + e.getMessage());
			}
		} while (!esIntValido);
		return intValido;
	}

	/**
	 * Pide un double válido, comprueba que no sea menor que 0 ni una letra.
	 * 
	 * @param sc      Scanner utilizado.
	 * @param mensaje Mensaje que imprimirá al usuario.
	 * @return Devuelve el valor double válido.
	 */
	public static double pedirDoubleValido(Scanner sc, String mensaje) {
		boolean esDoubleValido = false;
		double doubleValido = 0;
		do {
			try {
				System.out.println(mensaje);
				doubleValido = Double.parseDouble(sc.nextLine());

				if (doubleValido < 0)
					throw new IllegalArgumentException("El número no puede ser negativo.");
				esDoubleValido = true;

			} catch (NumberFormatException e) {
				System.out.println("\nError, debes introducir un número decimal válido (Sin letras).");
			} catch (IllegalArgumentException e) {
				System.out.println("\nError:" + e.getMessage());
			}
		} while (!esDoubleValido);
		return doubleValido;
	}

	/**
	 * Pide un int valido que se encuentre entre el 1 y el 8 incluyendo ambos
	 * numeros.
	 * 
	 * @param sc Scanner utilizado para leer la opcion del usuario.
	 * @return Devuelve la opción válida seleccionada por el usuario.
	 */
	public static int pedirOpcionValida(Scanner sc) {
		int opcion = 0;
		do {
			opcion = pedirIntValido(sc, "\nIntroduce una opción (1-8): ");
			if (opcion < 1 || opcion > 8) {
				System.out.println("Error: Debes introducir un número del 1 al 8.");
				imprimirMenu();
			}

		} while (opcion < 1 || opcion > 8);
		return opcion;
	}

	/**
	 * Pide un String y se asegura de que no esté vacío.
	 * 
	 * @param sc      Scanner utilizado para recibir el String.
	 * @param mensaje Mensaje a imprimir para el usuario.
	 * @return Devuelve el String válido.
	 */
	public static String pedirStringValido(Scanner sc, String mensaje) {
		String stringValido = "";
		boolean esValido = false;
		do {
			try {
				System.out.println(mensaje);
				stringValido = sc.nextLine();
				if (stringValido == null || stringValido.isBlank())
					throw new IllegalArgumentException("El texto no puede estar vacío");
				esValido = true;
			} catch (IllegalArgumentException e) {
				System.out.println("\nError: " + e.getMessage());
			}
		} while (!esValido);
		return stringValido;
	}

	/**
	 * Pide la información del agente al usuario y si no existe lo añade.
	 * 
	 * @param sc     Scanner utilizado para recibir la información del agente.
	 * @param gestor GestorListaAgentes utilizado para añadir al agente.
	 */
	public static void anadirAgente(Scanner sc, GestorListaAgentes gestor) {
		String nombreAgente = pedirStringValido(sc, "\nIntroduce el nombre del agente: ");
		String rol = pedirStringValido(sc, "\nIntroduce el rol del agente: ");
		int puntosCombate = pedirIntValido(sc, "\nIntroduce los puntos de combate del agente: ");
		double precioContrato = pedirDoubleValido(sc, "\nIntroduce el precio de contrato del agente: ");
		Agente agente = new Agente(nombreAgente, rol, puntosCombate, precioContrato);
		if (gestor.registrarAgente(agente) == true) {
			System.out.println("\nAgente añadido con éxito.");
		} else {
			System.out.println("\nEl agente ya existe.");
		}

	}

	/**
	 * Pide el nombre de un agente y si lo encuentra lo elimina.
	 * 
	 * @param sc     Scanner utilizado para recibir el nombre del agente.
	 * @param gestor GestorListaAgentes utilizado para eliminar al agente.
	 */
	public static void eliminarAgente(Scanner sc, GestorListaAgentes gestor) {
		String nombreAgente = pedirStringValido(sc, "\nIntroduce el nombre del agente: ");
		if (gestor.eliminarAgente(nombreAgente) == true) {
			System.out.println("\nAgente eliminado con éxito.");
		} else {
			System.out.println("\nEl agente no existe.");
		}
	}

	/**
	 * Método que muestra la lista de los agentes ordenada.
	 * 
	 * @param gestor GestorListaAgentes utilizado para obtener la lista ordenada.
	 */
	public static void mostrarRanking(GestorListaAgentes gestor) {
		ArrayList<Agente> agentesOrdenados = gestor.mostrarRanking();
		if (agentesOrdenados.isEmpty()) {
			System.out.println("\nNo hay agentes para mostrar");
		} else {
			System.out.println("\n--- RANKING DE AGENTES ---");
			for (Agente a : agentesOrdenados) {
				System.out.println(a);
			}
		}
	}

	/**
	 * Muestra la inversión total en agentes.
	 * 
	 * @param gestor GestorListaAgentes utilizado para calcular la inversión total.
	 */
	public static void verInversionTotal(GestorListaAgentes gestor) {
		double inversionTotal = gestor.calcularInversionTotal();
		System.out.println("\nLa inversion total es de " + inversionTotal + "€.");
	}

	/**
	 * Busca a un agente por su nombre y si lo encuentra pide el nuevo rol y lo
	 * modifica.
	 * 
	 * @param sc     Scanner utilizado para saber el nombre del agente y
	 *               posreriormente su nuevo rol.
	 * @param gestor GestorListaAgentes utilizado para modificar el rol.
	 */
	public static void modificarRolAgente(Scanner sc, GestorListaAgentes gestor) {
		String nombreAgente = pedirStringValido(sc, "\nIntroduce el nombre del agente: ");
		Agente agente = gestor.buscarPorCodename(nombreAgente);
		if (agente != null) {
			String rol = pedirStringValido(sc, "\nIntroduce el nuevo rol del agente: ");
			agente.setRol(rol);
			System.out.println("\nRol cambiado con éxito");
		} else {
			System.out.println("\nEl agente no existe.");
		}
	}

	/**
	 * Busca un agente por su nombre y si lo encuentra pide el nuevo precio de su
	 * contrato y lo modifica.
	 * 
	 * @param sc     Scanner utilizado para saber el nuevo precio del contrato.
	 * @param gestor GestorListaAgentes para modificar el precio del contrato.
	 */
	public static void modificarPrecioContrato(Scanner sc, GestorListaAgentes gestor) {
		String nombreAgente = pedirStringValido(sc, "\nIntroduce el nombre del agente: ");
		Agente agente = gestor.buscarPorCodename(nombreAgente);
		if (agente != null) {
			double precioContrato = pedirDoubleValido(sc, "\nIntroduce el nuevo precio del contrato: ");
			agente.setPrecioContrato(precioContrato);
			System.out.println("\nPrecio cambiado con éxito");
		} else {
			System.out.println("\nEl agente no existe.");
		}
	}

	/**
	 * Busca un agente por su nombre y si lo encuentra pide una cantidad de puntos y
	 * los suma a los puntos del agente.
	 * 
	 * @param sc     Scanner utilizado para saber la cantidad de puntos a sumar.
	 * @param gestor GestorListaAgentes utilizado para modificar los puntos de
	 *               combate del agente.
	 */
	public static void anadirPuntosCombate(Scanner sc, GestorListaAgentes gestor) {
		String nombreAgente = pedirStringValido(sc, "\nIntroduce el nombre del agente: ");
		Agente agente = gestor.buscarPorCodename(nombreAgente);
		if (agente != null) {
			int puntosNuevos = pedirIntValido(sc, "\nIntroduce cuántos puntos le vas a sumar al agente: ");
			int suma = agente.getPuntosCombate() + puntosNuevos;
			agente.setPuntosCombate(suma);
			System.out.println("\nPuntos sumados con éxito.");
		} else {
			System.out.println("\nEl agente no existe.");
		}
	}
}
