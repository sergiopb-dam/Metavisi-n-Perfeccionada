package metavision;

import java.util.ArrayList;
import java.util.Collections;

public class GestorListaAgentes {
	private ArrayList<Agente> agentes;

	/**
	 * Construye un nuevo gestor de agentes e inicializa la lista como un ArrayList
	 * vacío.
	 */
	public GestorListaAgentes() {
		agentes = new ArrayList<>();
	}

	/**
	 * Método que busca si la lista contiene un agente y si no lo encuentra lo crea.
	 * 
	 * @param a Agente que se le aporta al método.
	 * @return Devuelve null si encontró al agente en la lista y sino, devuelve al
	 *         nuevo agente.
	 */
	public boolean registrarAgente(Agente a) {
		boolean agenteRegistrado = false;
		if (!agentes.contains(a)) {
			agentes.add(a);
			agenteRegistrado = true;
		}
		return agenteRegistrado;
	}

	/**
	 * Método que busca a un agente por su codename.
	 * 
	 * @param codename Código del agente a buscar.
	 * @return Devuelve null si no lo encontró y al agente si lo encuentra;
	 */
	public Agente buscarPorCodename(String codename) {
		Agente agente = null;
		for (Agente a : agentes) {
			if (a.getCodename().equalsIgnoreCase(codename)) {
				agente = a;
				break;
			}
		}
		return agente;
	}

	/**
	 * Método que busca a un agente por su codename y si lo encuentra lo elimina.
	 * 
	 * @param codename Código del agente a buscar.
	 * @return Devuelve true si lo elimina y false si no lo encontró.
	 */
	public boolean eliminarAgente(String codename) {
		Agente agente = buscarPorCodename(codename);
		return agentes.remove(agente);
	}

	/**
	 * Método que comprueba si la lista no está vacía y si no lo está devuelve la
	 * lista ordenada.
	 */
	public ArrayList<Agente> mostrarRanking() {
		ArrayList<Agente> copiaOrdenada = new ArrayList<>(this.agentes);
		if (!copiaOrdenada.isEmpty()) {
			Collections.sort(copiaOrdenada);
		}
		return copiaOrdenada;
	}

	/**
	 * Método que calcula la suma de todos los contratos de los agentes.
	 * 
	 * @return Devuelve la inversión total de los contratos.
	 */
	public double calcularInversionTotal() {
		double sumaTotal = 0;
		if (!agentes.isEmpty()) {
			for (Agente a : agentes) {
				sumaTotal += a.getPrecioContrato();
			}
		}
		return sumaTotal;
	}
}
