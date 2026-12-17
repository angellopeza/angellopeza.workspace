package tipos;

import java.util.Objects;

public class Coche {

	private final String matricula;
	private final String marca;
	private final String modelo;
	private Double precioEstimado;
	private Estado estado;

	public Coche(String matricula, String marca, String modelo, Double precioEstimado, Estado estado) {
		if (matricula == null || matricula.isBlank()) {
			throw new IllegalArgumentException("La matrícula no puede ser nula ni estar vacía.");
		}
		if (marca == null || marca.isBlank()) {
			throw new IllegalArgumentException("La marca no puede ser nula ni estar vacía.");
		}
		if (modelo == null || modelo.isBlank()) {
			throw new IllegalArgumentException("El modelo no puede ser nulo ni estar vacío.");
		}
		if (precioEstimado == null || precioEstimado < 0) {
			throw new IllegalArgumentException("El precio estimado no puede ser nulo ni negativo.");
		}
		if (estado == null) {
			throw new IllegalArgumentException("El estado del coche no puede ser nulo.");
		}

		this.matricula = matricula;
		this.marca = marca;
		this.modelo = modelo;
		this.precioEstimado = precioEstimado;
		this.estado = estado;
	}

	public Double getPrecioEstimado() {
		return precioEstimado;
	}

	public void setPrecioEstimado(Double precioEstimado) {
		if (precioEstimado == null || precioEstimado < 0) {
			throw new IllegalArgumentException("El precio estimado no puede ser nulo ni negativo.");
		}
		this.precioEstimado = precioEstimado;
	}

	public Estado getEstado() {
		return estado;
	}

	public void setEstado(Estado estado) {
		if (estado == null) {
			throw new IllegalArgumentException("El estado del coche no puede ser nulo.");
		}
		this.estado = estado;
	}

	public String getMatricula() {
		return matricula;
	}

	public String getMarca() {
		return marca;
	}

	public String getModelo() {
		return modelo;
	}

	@Override
	public String toString() {
		return "Coche [matricula=" + matricula + ", marca=" + marca + ", modelo=" + modelo + ", precioEstimado="
				+ precioEstimado + ", estado=" + estado + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(matricula == null ? null : matricula.toLowerCase());
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Coche other = (Coche) obj;
		if (matricula == null) {
			return other.matricula == null;
		}
		return matricula.equalsIgnoreCase(other.matricula);
	}

	public Double descuento(Integer des) {

		Double res = getPrecioEstimado();

		res = res - (res * des) / 100;

		return res;

	}

	public Double diferenciaEntreCoche(Coche c) {

		Double precioActual = getPrecioEstimado();
		Double precioComparacion = c.getPrecioEstimado();

		Double Resultado = precioActual - precioComparacion;

		return Resultado;

	}

	public boolean reparar() {

		if (estado == Estado.AVERIADO) {
			estado = Estado.ARREGLADO;
			return true;
		}

		return false;

	}

	public String clasificarPrecio(Coche c1, Coche c2) {

		String resultado;

		if (c1 == null || c2 == null) {
			resultado = "INVALIDO";
		} else {
			Double precioCoche = this.getPrecioEstimado();
			Double precioCocheC1 = c1.getPrecioEstimado();
			Double precioCocheC2 = c2.getPrecioEstimado();

			if (precioCoche.equals(precioCocheC1) && precioCocheC2.equals(precioCoche)) {
				// Los tres precios son iguales
				resultado = "Tiene el mismo precio";
			} else if (!precioCoche.equals(precioCocheC1) && !precioCocheC2.equals(precioCoche)
					&& !precioCocheC2.equals(precioCocheC1)) {
				// Los tres precios son distintos
				resultado = "Ninguno tiene el mismo precio";
			} else {
				// Si no son todos iguales ni todos distintos, hay dos iguales
				resultado = "Dos coches tienen el mismo precio";
			}
		}

		return resultado;
	}

}