package tipos;

import java.util.Objects;

/**
 * EJERCICIO 1 (Estructura básica de clase y objeto).
 * Representa una canción dentro de una plataforma de streaming.
 */
public class Cancion {

	private final String codigo;
	private String titulo;
	private String artista;
	private Integer duracionSegundos;
	private Integer reproducciones;
	private Boolean favorita;

	/**
	 * Constructor completo con los 6 atributos.
	 */
	public Cancion(String codigo, String titulo, String artista, Integer duracionSegundos,
			Integer reproducciones, Boolean favorita) {
		this.codigo = codigo;
		this.titulo = titulo;
		this.artista = artista;
		this.duracionSegundos = duracionSegundos;
		this.reproducciones = reproducciones;
		this.favorita = favorita;
	}

	/**
	 * Constructor reducido: inicia reproducciones a 0 y favorita a false.
	 * Delega en el constructor completo con this(...).
	 */
	public Cancion(String codigo, String titulo, String artista, Integer duracionSegundos) {
		this(codigo, titulo, artista, duracionSegundos, 0, false);
	}

	// ---- Getters de todos los atributos ----

	public String getCodigo() {
		return codigo;
	}

	public String getTitulo() {
		return titulo;
	}

	public String getArtista() {
		return artista;
	}

	public Integer getDuracionSegundos() {
		return duracionSegundos;
	}

	public Integer getReproducciones() {
		return reproducciones;
	}

	public Boolean getFavorita() {
		return favorita;
	}

	// ---- Setters solo para titulo y artista ----

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public void setArtista(String artista) {
		this.artista = artista;
	}

	// ---- Métodos de negocio ----

	public void reproducir() {
		reproducciones++;
	}

	public void reproducirVarias(Integer veces) {
		if (veces != null && veces > 0) {
			reproducciones += veces;
		}
	}

	public void marcarFavorita() {
		favorita = true;
	}

	public void quitarFavorita() {
		favorita = false;
	}

	/**
	 * Propiedad derivada: duración en minutos (60.0 para evitar división entera).
	 */
	public Double getDuracionMinutos() {
		return duracionSegundos / 60.0;
	}

	/**
	 * Propiedad derivada: una canción es larga si dura 240 segundos (4 min) o más.
	 */
	public Boolean esLarga() {
		return duracionSegundos >= 240;
	}

	// ---- Métodos sobrescritos de Object ----

	@Override
	public String toString() {
		return "Cancion [codigo=" + codigo + ", titulo=" + titulo + ", artista=" + artista
				+ ", duracionSegundos=" + duracionSegundos + ", reproducciones=" + reproducciones
				+ ", favorita=" + favorita + "]";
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
		Cancion other = (Cancion) obj;
		return Objects.equals(codigo, other.codigo);
	}
}
