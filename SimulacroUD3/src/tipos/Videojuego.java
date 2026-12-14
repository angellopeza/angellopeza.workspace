package tipos;

import java.util.Objects;

/* ATRIBUTOS */

public class Videojuego {
	private final String codigo;
	private String titulo;
	private Integer minutosJugados;
	private Boolean completado;
	
	
	
/* CONSTRUCTORES */
	
	public Videojuego(String codigo, String titulo, Integer minutosJugados, Boolean completado) {
		this.codigo = codigo;
		this.titulo = titulo;
		this.minutosJugados = minutosJugados;
		this.completado = completado;
	}
	
	public Videojuego(String codigo, String titulo) {
		this.codigo = codigo;
		this.titulo = titulo;
		this.minutosJugados = 0;
		this.completado = false;
		
		
		
/* GETTERS & SETTERS */
		
	}
	public String getCodigo() {
		return codigo;
	}
	public String getTitulo() {
		return titulo;
	}
	public String setTitulo() {
		return titulo;
	}
	public Integer getMinutosJugados() {
		return minutosJugados;
	}
	public Boolean getCompletado() {
		return completado;
	}
	public Double getHorasJugadas() {
		return  this.getMinutosJugados()/60.0;
	}
	
	
	
	
/* METODOS */
	
	@Override
	public String toString() {
		return "Videojuego [codigo: " + codigo + ", titulo: " + titulo + ", minutosJugados: " + minutosJugados + ", completado: " + 	completado + "]";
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
		Videojuego other = (Videojuego) obj;
		return Objects.equals(codigo, other.codigo);
	}

	public void jugar(Integer minutos) {
		if(minutos > 0 && this.completado!=true) {
			this.minutosJugados += minutos;
		}else {
			if(minutos < 0) {
				System.out.println("Minutos no válidos");
			}else {
				System.out.println("Juego Completado");
			}
		}
	}
	
	public void completar() {
		this.completado = true;
	}
	
}
