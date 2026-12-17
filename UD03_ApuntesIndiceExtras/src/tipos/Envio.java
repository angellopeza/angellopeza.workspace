package tipos;

import java.util.Objects;

/**
 * Clase entidad Envio para el proyecto KitExamenUD3_Extras.
 * Representa un paquete gestionado por una empresa de mensajería.
 */
public class Envio {

	private final String codigo; // Identidad única e inmutable (sin setter)
	private String destino;
	private Double pesoKg;
	private Double coste;
	private Boolean urgente;
	private Boolean entregado;

	/**
	 * Constructor completo.
	 */
	public Envio(String codigo, String destino, Double pesoKg, Double coste,
			Boolean urgente, Boolean entregado) {
		this.codigo = codigo;
		this.destino = destino;
		this.pesoKg = pesoKg;
		this.coste = coste;
		this.urgente = urgente;
		this.entregado = entregado;
	}

	/**
	 * Constructor reducido: crea un envío estándar (no urgente) y pendiente (no entregado).
	 * Delega en el constructor completo con this(...) como primera instrucción.
	 */
	public Envio(String codigo, String destino, Double pesoKg, Double coste) {
		this(codigo, destino, pesoKg, coste, false, false);
	}

	// ---- Getters de todos los atributos ----

	public String getCodigo() {
		return codigo;
	}

	public String getDestino() {
		return destino;
	}

	public Double getPesoKg() {
		return pesoKg;
	}

	public Double getCoste() {
		return coste;
	}

	public Boolean getUrgente() {
		return urgente;
	}

	public Boolean getEntregado() {
		return entregado;
	}

	// ---- Setter selectivo (solo permitimos modificar el destino directamente) ----

	public void setDestino(String destino) {
		this.destino = destino;
	}

	// ---- Métodos de negocio ----

	public void marcarUrgente() {
		urgente = true;
	}

	public void marcarEntregado() {
		entregado = true;
	}

	/**
	 * Propiedad derivada: coste final con IVA (21 %). No se guarda como atributo.
	 */
	public Double getCosteConIva() {
		return coste * 1.21;
	}

	/**
	 * Propiedad derivada: peso convertido a gramos.
	 */
	public Double getPesoGramos() {
		return pesoKg * 1000.0;
	}

	// ---- Métodos sobrescritos de Object (misma plantilla que docs/PLANTILLA_equals_hashCode_toString.txt) ----

	@Override
	public String toString() {
		return "Envio [codigo=" + codigo + ", destino=" + destino + ", pesoKg=" + pesoKg
				+ ", coste=" + coste + ", urgente=" + urgente + ", entregado=" + entregado + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(codigo);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj) {
			return true;
		}
		if (obj == null) {
			return false;
		}
		if (getClass() != obj.getClass()) {
			return false;
		}
		Envio other = (Envio) obj;
		return Objects.equals(this.codigo, other.codigo);
	}
}
