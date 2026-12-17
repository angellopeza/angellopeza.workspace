package tipos;

import java.util.ArrayList;
import java.util.List;

/**
 * Clase contenedora que agrupa objetos Libro (relación TIENE-UN).
 * Incluye ejercicios resueltos y comentados de:
 * - Pregunta 2: gestión básica y bucles con break.
 * - Pregunta 3: consultas con bucles (filtrado, búsqueda booleana, índice, media y parejas).
 * - Pregunta 4 (English): classic for looking at i-1 and i+1 with break.
 * - Pregunta 5: recursividad de suma con método auxiliar privado.
 * - Pregunta 6: mayor/máxima racha con bucles anidados y break (+ variante difícil).
 * - Pregunta 7: mínimos (simple y condicional).
 *
 * Normas aplicadas (como en el simulacro del profesor):
 * - Sin streams, sin lambdas y sin continue.
 * - Un único return final en cada método que devuelve un valor.
 * - Uso de break cuando se encuentra un resultado o se rompe una racha.
 */
public class Biblioteca {

	private final String nombre;
	private List<Libro> libros;

	public Biblioteca(String nombre) {
		this.nombre = nombre;
		this.libros = new ArrayList<>();
	}

	public String getNombre() {
		return nombre;
	}

	/**
	 * Copia defensiva superficial: devolver new ArrayList<>(libros) evita que
	 * desde fuera puedan hacer biblioteca.getLibros().clear() o .add(...)
	 * y corromper la lista interna de la biblioteca.
	 */
	public List<Libro> getLibros() {
		return new ArrayList<>(libros);
	}

	// =========================================================================
	// PREGUNTA 2: Clase con métodos y bucles (gestión básica de la colección)
	// =========================================================================

	/**
	 * Busca un libro por su ISBN. Devuelve null si isbn es null o no existe.
	 * Usamos equals (no ==) para comparar String y break para dejar de recorrer
	 * en cuanto encontramos el libro.
	 */
	public Libro buscarLibro(String isbn) {
		Libro res = null;
		if (isbn != null) {
			for (Libro libro : libros) {
				if (libro.getIsbn().equals(isbn)) {
					res = libro;
					break;
				}
			}
		}
		return res;
	}

	/**
	 * Añade un libro si no es null y no existe ya otro con el mismo ISBN.
	 * Reutiliza buscarLibro para no repetir el bucle de búsqueda.
	 */
	public Boolean agregarLibro(Libro libro) {
		Boolean res = false;
		if (libro != null && buscarLibro(libro.getIsbn()) == null) {
			libros.add(libro);
			res = true;
		}
		return res;
	}

	/**
	 * Elimina el libro con el ISBN indicado.
	 * Usamos for clásico con índice i (en lugar de for-each) porque modificar
	 * una lista con remove() dentro de un for-each provoca ConcurrentModificationException.
	 * En cuanto lo eliminamos, salimos con break.
	 */
	public Boolean eliminarLibro(String isbn) {
		Boolean res = false;
		if (isbn != null) {
			for (int i = 0; i < libros.size(); i++) {
				if (libros.get(i).getIsbn().equals(isbn)) {
					libros.remove(i);
					res = true;
					break;
				}
			}
		}
		return res;
	}

	/**
	 * Devuelve cuántos libros hay registrados actualmente.
	 */
	public Integer contarLibros() {
		return libros.size();
	}

	/**
	 * Devuelve una nueva lista con los libros que NO están prestados,
	 * conservando el orden de inserción y sin tocar la lista original.
	 */
	public List<Libro> obtenerDisponibles() {
		List<Libro> res = new ArrayList<>();
		for (Libro libro : libros) {
			if (!libro.getPrestado()) {
				res.add(libro);
			}
		}
		return res;
	}

	/**
	 * Patrón acumulador: suma el total de páginas de todos los libros.
	 */
	public Integer totalPaginas() {
		Integer res = 0;
		for (Libro libro : libros) {
			res += libro.getPaginas();
		}
		return res;
	}

	// =========================================================================
	// PREGUNTA 3: Clase con métodos y bucles (consultas y doble bucle)
	// =========================================================================

	/**
	 * Filtrado parametrizado: devuelve los libros con al menos minimoPaginas páginas.
	 */
	public List<Libro> obtenerLibrosLargos(Integer minimoPaginas) {
		List<Libro> res = new ArrayList<>();
		if (minimoPaginas != null) {
			for (Libro libro : libros) {
				if (libro.getPaginas() >= minimoPaginas) {
					res.add(libro);
				}
			}
		}
		return res;
	}

	/**
	 * Patrón "existe" (búsqueda booleana con salida temprana):
	 * comprueba si hay algún libro sin empezar (0 páginas leídas) y con más de
	 * 'umbral' páginas. Apenas encuentra uno, res pasa a true y corta con break.
	 */
	public Boolean existeLibroSinLeerConMasDe(Integer umbral) {
		Boolean res = false;
		if (umbral != null) {
			for (Libro libro : libros) {
				if (libro.getPaginasLeidas().equals(0) && libro.getPaginas() > umbral) {
					res = true;
					break;
				}
			}
		}
		return res;
	}

	/**
	 * Devuelve la posición (índice) del primer libro cuyo título coincida
	 * ignorando mayúsculas/minúsculas, o -1 si no existe.
	 * Usamos for clásico porque necesitamos conocer la variable índice i.
	 */
	public Integer buscarIndicePorTitulo(String titulo) {
		Integer res = -1;
		if (titulo != null) {
			for (int i = 0; i < libros.size(); i++) {
				if (libros.get(i).getTitulo().equalsIgnoreCase(titulo)) {
					res = i;
					break;
				}
			}
		}
		return res;
	}

	/**
	 * Calcula la media de páginas por libro.
	 * Siempre comprobamos si la lista está vacía antes de dividir para evitar
	 * división por cero (o NaN en double).
	 */
	public Double mediaPaginas() {
		Double res = 0.0;
		if (!libros.isEmpty()) {
			res = (double) totalPaginas() / libros.size();
		}
		return res;
	}

	/**
	 * Cuenta cuántas parejas de libros distintos suman exactamente objetivoPaginas.
	 * - j empieza en i + 1 para:
	 *   1) Evitar que un libro forme pareja consigo mismo (i != j).
	 *   2) Evitar contar la misma pareja dos veces (si cuento A+B, no vuelvo a contar B+A).
	 * - Usamos objetivoPaginas.equals(...) porque estamos comparando objetos Integer.
	 */
	public Integer contarParejasQueSuman(Integer objetivoPaginas) {
		Integer res = 0;
		if (objetivoPaginas != null) {
			for (int i = 0; i < libros.size(); i++) {
				for (int j = i + 1; j < libros.size(); j++) {
					Integer suma = libros.get(i).getPaginas() + libros.get(j).getPaginas();
					if (objetivoPaginas.equals(suma)) {
						res++;
					}
				}
			}
		}
		return res;
	}

	// =========================================================================
	// PREGUNTA 4 (ENGLISH): Classic for looking before (i-1) and after (i+1)
	// =========================================================================

	/**
	 * Returns the first book that has strictly fewer pages than both the previous
	 * and the next book in insertion order (a "local minimum" or valley).
	 * The first (index 0) and last (size - 1) books cannot be local minima because
	 * they are missing one neighbor.
	 * Returns null if no such book exists or if there are fewer than three books.
	 * Stops immediately with break when the first local minimum is found.
	 */
	public Libro firstLocalMinimum() {
		Libro result = null;
		// Loop runs from 1 to size() - 2 so i - 1 and i + 1 are always valid indices.
		// If size() < 3, the condition (1 < size() - 1) is immediately false and result stays null.
		for (int i = 1; i < libros.size() - 1; i++) {
			int previousPages = libros.get(i - 1).getPaginas();
			int currentPages = libros.get(i).getPaginas();
			int nextPages = libros.get(i + 1).getPaginas();
			if (currentPages < previousPages && currentPages < nextPages) {
				result = libros.get(i);
				break;
			}
		}
		return result;
	}

	// =========================================================================
	// PREGUNTA 5: Recursividad suma (con método auxiliar privado)
	// =========================================================================

	/**
	 * Método público de entrada: oculta el índice inicial (0) a quien llama.
	 * Devuelve la suma total de páginas leídas entre todos los libros sin usar bucles.
	 */
	public Integer sumarPaginasLeidasRecursivo() {
		return sumarPaginasLeidasRecursivo(0);
	}

	/**
	 * Método auxiliar privado recursivo que recibe el índice actual 'i'.
	 * Traza mental con 3 libros [50, 20, 30]:
	 * - i = 0 -> 50 + rec(1)
	 * - i = 1 -> 20 + rec(2)
	 * - i = 2 -> 30 + rec(3)
	 * - i = 3 -> caso base -> 0
	 * Al volver la pila: 30+0=30 -> 20+30=50 -> 50+50=100.
	 */
	private Integer sumarPaginasLeidasRecursivo(int i) {
		Integer res = 0;
		// Caso base: si hemos llegado al final (o la lista estaba vacía), no queda nada que sumar.
		if (i == libros.size()) {
			res = 0;
		} else {
			// Caso recursivo: sumamos el libro actual más el resultado del resto de la lista.
			res = libros.get(i).getPaginasLeidas() + sumarPaginasLeidasRecursivo(i + 1);
		}
		return res;
	}

	// =========================================================================
	// PREGUNTA 6: MAYOR/MÁXIMA RACHA con bucles anidados (+ complicado)
	// =========================================================================

	/**
	 * Calcula la longitud de la racha consecutiva más larga donde el número de páginas
	 * es estrictamente creciente (>), resuelta mediante BUCLES ANIDADOS y break.
	 *
	 * ¿Cómo funcionan los dos bucles?
	 * - Bucle externo (i): prueba cada posición como el INICIO de una posible racha.
	 *   Por eso rachaActual empieza en 1 (el propio libro en i ya forma una racha de longitud 1).
	 * - Bucle interno (j = i + 1): intenta alargar esa racha mirando si cada libro j
	 *   supera estrictamente al inmediatamente anterior (j - 1).
	 *   Si NO lo supera, la racha se ha roto y hacemos break para no seguir avanzando desde i.
	 * - Al terminar el bucle interno actualizamos rachaMaxima si hemos batido el récord.
	 *
	 * Nota: si la lista está vacía, el bucle externo no entra y devuelve 0.
	 * Comparado con el simulacro (un solo bucle), esta versión anidada es más costosa
	 * en tiempo (O(n^2) frente a O(n)), pero es muy útil cuando el enunciado pide
	 * explorar posibles inicios de tramo o combinar varias condiciones complejas.
	 */
	public Integer mayorRachaCrecienteAnidada() {
		Integer rachaMaxima = 0;
		for (int i = 0; i < libros.size(); i++) {
			Integer rachaActual = 1;
			for (int j = i + 1; j < libros.size(); j++) {
				if (libros.get(j).getPaginas() > libros.get(j - 1).getPaginas()) {
					rachaActual++;
				} else {
					// La racha iniciada en 'i' se rompe aquí; ya no puede seguir creciendo.
					break;
				}
			}
			if (rachaActual > rachaMaxima) {
				rachaMaxima = rachaActual;
			}
		}
		return rachaMaxima;
	}

	/**
	 * Variante MÁS COMPLICADA de racha con bucles anidados:
	 * devuelve la longitud de la racha consecutiva más larga de libros que cumplan
	 * DOS condiciones a la vez:
	 *   1) Todos deben estar disponibles (!prestado).
	 *   2) Sus páginas deben ser estrictamente crecientes respecto al anterior.
	 * Si todos están prestados o la lista está vacía, devuelve 0.
	 */
	public Integer mayorRachaDisponiblesCreciente() {
		Integer rachaMaxima = 0;
		for (int i = 0; i < libros.size(); i++) {
			// Solo iniciamos una racha si el libro de partida 'i' está disponible.
			if (!libros.get(i).getPrestado()) {
				Integer rachaActual = 1;
				for (int j = i + 1; j < libros.size(); j++) {
					Libro actual = libros.get(j);
					Libro anterior = libros.get(j - 1);
					if (!actual.getPrestado() && actual.getPaginas() > anterior.getPaginas()) {
						rachaActual++;
					} else {
						// Si el libro j está prestado O no supera al anterior, se corta la racha.
						break;
					}
				}
				if (rachaActual > rachaMaxima) {
					rachaMaxima = rachaActual;
				}
			}
		}
		return rachaMaxima;
	}

	// =========================================================================
	// PREGUNTA 7: Preguntas de mínimos (simple y condicional)
	// =========================================================================

	/**
	 * Mínimo simple sobre objetos: devuelve el libro con menos páginas.
	 * - Inicializamos res = null (nunca pongas un número mágico como 999999).
	 * - El primer libro siempre sustituye a null gracias al cortocircuito (res == null || ...).
	 * - Usamos < estricto (no <=) para que, en caso de empate, gane el primero registrado.
	 * - Si la biblioteca está vacía, devuelve null.
	 */
	public Libro libroConMenosPaginas() {
		Libro res = null;
		for (Libro libro : libros) {
			if (res == null || libro.getPaginas() < res.getPaginas()) {
				res = libro;
			}
		}
		return res;
	}

	/**
	 * Mínimo CONDICIONAL (trampa típica de examen):
	 * devuelve el libro DISPONIBLE (!prestado) con menos páginas.
	 * OJO: la condición del filtro (!libro.getPrestado()) DEBE ir en un if EXTERIOR.
	 * Si la mezclas con OR junto a res == null, acabarías guardando un libro prestado.
	 * Si no hay ningún libro disponible o la lista está vacía, devuelve null.
	 */
	public Libro libroDisponibleMasCorto() {
		Libro res = null;
		for (Libro libro : libros) {
			if (!libro.getPrestado()) {
				if (res == null || libro.getPaginas() < res.getPaginas()) {
					res = libro;
				}
			}
		}
		return res;
	}
}
