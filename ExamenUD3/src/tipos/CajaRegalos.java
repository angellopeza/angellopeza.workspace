package tipos;

import java.util.Objects;

public class CajaRegalos {
	
	// ATRIBUTOS
	private final String codigo;
	private String destino;
	private final Integer capacidad;
	private Integer regalos;
	
	// CONSTRUCTORES
	public CajaRegalos(String codigo, String destino, Integer capacidad, Integer regalos) {
		this.codigo = codigo;
		this.destino = destino;
		this.capacidad = capacidad;
		this.regalos = regalos;
	}

	public CajaRegalos(String codigo, String destino, Integer capacidad) {
		this.codigo = codigo;
		this.destino = destino;
		this.capacidad = capacidad;
		CajaRegalos.this.regalos=0; // ¿? Bien
	}
	
	// GETTERS & SETTERS
	public String getDestino() {
		return destino;
	}

	public void setDestino(String destino) {
		this.destino = destino;
	}

	public String getCodigo() {
		return codigo;
	}

	public Integer getCapacidad() {
		return capacidad;
	}

	public Integer getRegalos() {
		return regalos;
	}
	
	// METODOS
	
	@Override
	public String toString() {
		return "CajaRegalos [codigo=" + codigo + ", destino=" + destino + ", capacidad=" + capacidad + ", regalos="
				+ regalos + "]";
	}
	
	@Override
	public int hashCode() {
		return Objects.hash(codigo);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		CajaRegalos other = (CajaRegalos) obj;
		return Objects.equals(codigo, other.codigo);
	}

	public Boolean sacarRegalos(Integer cantidad) {
		Boolean res=false;
			if(cantidad != null & cantidad>0 & cantidad<=regalos) {
				res=true;
			}
		return res;
	}

	public Boolean meterRegalos(Integer cantidad) {
		Boolean res=false;
			if(cantidad !=null && cantidad>0 && capacidad-regalos>=cantidad) {
				res=true;
			}
		return res;
	}
	
	public Double getPorcentajeOcupacion() { // ESTE DA MAL REVISAR % /////////////////////////////
		Double res=0.0;
			res= capacidad-regalos/100.0;
		return res;
	}

	
	
}
