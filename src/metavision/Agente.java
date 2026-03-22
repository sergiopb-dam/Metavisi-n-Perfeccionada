package metavision;

import java.util.Objects;

/**
 * Representa a un agente de Valorant con sus estadísticas yu costes. Los
 * agentes se copmparan por sus puntos de combate de forma descendente.
 * 
 * @author Sergio
 * 
 * @version 1.0
 */
public class Agente implements Comparable<Agente> {

	private String codename;
	private String rol;
	private int puntosCombate;
	private double precioContrato;

	/**
	 * Crea un nuevo agente validando sus datos iniciales.
	 * 
	 * @param codename       Nombre en clave (no puede estar vacío).
	 * @param rol            Rol del agente (no puede estar vacío).
	 * @param puntosCombate  Puntos de habilidad (deben ser >= 0).
	 * @param precioContrato Coste del contrato (debe ser >= 0).
	 * @throws IllegalArgumentException si algún parámetro no cumple las
	 *                                  restricciones.
	 */
	public Agente(String codename, String rol, int puntosCombate, double precioContrato) {
		setCodename(codename);
		setRol(rol);
		setPuntosCombate(puntosCombate);
		setPrecioContrato(precioContrato);
	}

	public String getCodename() {
		return codename;
	}

	/**
	 * Establece un nuevo código de nombre al agente
	 * 
	 * @param codename El nuevo código del agente
	 * @throws IllegalArgumentException si el nuevo código es nulo o está en blanco.
	 */
	public void setCodename(String codename) {
		if (codename == null || codename.isBlank()) {
			throw new IllegalArgumentException("\nEl codename no puede estar vacío.");
		}
		this.codename = codename;
	}

	public String getRol() {
		return rol;
	}

	/**
	 * Establece un nuevo rol al agente
	 * 
	 * @param rol Nuevo rol que tendrá el agente
	 * @throws IllegalArgumentException si el rol es nulo o está en blanco.
	 */
	public void setRol(String rol) {
		if (rol == null || rol.isBlank()) {
			throw new IllegalArgumentException("\nEl rol no puede estar vacío.");
		}
		this.rol = rol;
	}

	public int getPuntosCombate() {
		return puntosCombate;
	}

	/**
	 * Actualiza los puntos de combate del agente.
	 * 
	 * @param puntosCombate Los nuevos puntos de combate del agente.
	 * @throws IllegalArgumentException si los puntos son menor a 0.
	 */
	public void setPuntosCombate(int puntosCombate) {
		if (puntosCombate < 0) {
			throw new IllegalArgumentException("\nLos puntos de combate no pueden ser negativos.");
		}
		this.puntosCombate = puntosCombate;
	}

	public double getPrecioContrato() {
		return precioContrato;
	}

	/**
	 * Actualiza el precio del contrato del agente.
	 * 
	 * @param precioContrato El nuevo precio del contrato.
	 * @throws IllegalArgumentException si el precio es menor que 0.
	 */
	public void setPrecioContrato(double precioContrato) {
		if (precioContrato < 0) {
			throw new IllegalArgumentException("\nEl precio del contrato no puede ser negativo.");
		}
		this.precioContrato = precioContrato;
	}

	@Override
	public String toString() {
		return "Agente [código=" + codename + ", rol=" + rol + ", puntosCombate=" + puntosCombate + ", precioContrato="
				+ precioContrato + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(codename);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;

		if (obj == null || getClass() != obj.getClass())
			return false;

		Agente agente = (Agente) obj;

		return this.codename != null && this.codename.equalsIgnoreCase(agente.codename);
	}

	@Override
	public int compareTo(Agente o) {
		return Integer.compare(o.getPuntosCombate(), this.puntosCombate);
	}

}
