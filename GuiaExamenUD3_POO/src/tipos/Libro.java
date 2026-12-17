package tipos;

import java.util.Objects;

/**
 * PREGUNTA 1 (Estructura básica de clase y objeto).
 * Representa un libro dentro de una biblioteca.
 *
 * Lógica de diseño POO:
 * - Atributos private para proteger el estado (encapsulación).
 * - isbn es final porque define la identidad del libro y no debe cambiar.
 * - Constructores sobrecargados: el reducido delega en el completo con this(...).
 * - Getters para todos los atributos; setter solo para titulo (el resto se controla
 *   con métodos de negocio como leer, prestar y devolver).
 * - Propiedades derivadas (porcentaje leído y terminado) se calculan al vuelo,
 *   no se guardan como atributos para evitar datos incoherentes.
 * - equals y hashCode dependen exclusivamente de isbn.
 */
public class Libro {

	private final String isbn;
	private String titulo;
	private Integer paginas;
	private Integer paginasLeidas;
	private Boolean prestado;

	/**
	 * Constructor completo: inicializa todos los atributos del libro.
	 * Usamos this.atributo para distinguir el atributo del parámetro.
	 */
	public Libro(String isbn, String titulo, Integer paginas, Integer paginasLeidas, Boolean prestado) {
		this.isbn = isbn;
		this.titulo = titulo;
		this.paginas = paginas;
		this.paginasLeidas = paginasLeidas;
		this.prestado = prestado;
	}

	/**
	 * Constructor reducido (sobrecarga): crea un libro nuevo sin leer y disponible.
	 * Llama al constructor completo mediante this(...) como primera instrucción
	 * para no duplicar las asignaciones.
	 */
	public Libro(String isbn, String titulo, Integer paginas) {
		this(isbn, titulo, paginas, 0, false);
	}

	// ---- Getters (observabilidad) ----

	public String getIsbn() {
		return isbn;
	}

	public String getTitulo() {
		return titulo;
	}

	public Integer getPaginas() {
		return paginas;
	}

	public Integer getPaginasLeidas() {
		return paginasLeidas;
	}

	public Boolean getPrestado() {
		return prestado;
	}

	// ---- Setter selectivo (solo permitimos modificar el título) ----

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	// ---- Métodos básicos de negocio (comportamiento) ----

	/**
	 * Avanza la lectura del libro solo si el número de páginas es positivo
	 * y el libro NO está prestado. Si se pasa del total, se queda en el máximo.
	 */
	public void leer(Integer numPaginas) {
		if (numPaginas != null && numPaginas > 0 && !prestado) {
			if (paginasLeidas + numPaginas > paginas) {
				paginasLeidas = paginas;
			} else {
				paginasLeidas += numPaginas;
			}
		}
	}

	/**
	 * Marca el libro como prestado.
	 */
	public void prestar() {
		prestado = true;
	}

	/**
	 * Marca el libro como devuelto (disponible).
	 */
	public void devolver() {
		prestado = false;
	}

	/**
	 * Propiedad derivada: calcula el porcentaje leído sin almacenarlo en un atributo.
	 * Multiplicamos por 100.0 (double) para evitar división entera truncada.
	 */
	public Double getPorcentajeLeido() {
		Double res = 0.0;
		if (paginas != null && paginas > 0) {
			res = (paginasLeidas * 100.0) / paginas;
		}
		return res;
	}

	/**
	 * Propiedad derivada: indica si el libro se ha terminado de leer.
	 * Usamos .equals(...) y no == porque paginas y paginasLeidas son Integer (objetos).
	 */
	public Boolean estaTerminado() {
		return paginasLeidas.equals(paginas);
	}

	// ---- Métodos sobrescritos de Object ----

	@Override
	public String toString() {
		return "Libro [isbn=" + isbn + ", titulo=" + titulo + ", paginas=" + paginas
				+ ", paginasLeidas=" + paginasLeidas + ", prestado=" + prestado + "]";
	}

	@Override
	public int hashCode() {
		// Debe usar exactamente los mismos atributos que equals().
		return Objects.hash(isbn);
	}

	@Override
	public boolean equals(Object obj) {
		// 1. Si ambas referencias apuntan exactamente al mismo objeto en memoria.
		if (this == obj)
			return true;
		// 2. Descartamos null y objetos de una clase distinta.
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		// 3. Conversión segura (casting) y comparación lógica por contenido del isbn.
		Libro other = (Libro) obj;
		return Objects.equals(isbn, other.isbn);
	}
}
