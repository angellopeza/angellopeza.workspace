package tipos;

import java.util.ArrayList;
import java.util.List;

/**
 * Clase contenedora Playlist que resuelve los EJERCICIOS 2 al 10 de la pila de práctica.
 * Normas aplicadas: sin streams, sin lambdas, sin continue, un único return final
 * y uso de break donde corresponda.
 */
public class Playlist {

	private final String nombre;
	private List<Cancion> canciones;

	public Playlist(String nombre) {
		this.nombre = nombre;
		this.canciones = new ArrayList<>();
	}

	public String getNombre() {
		return nombre;
	}

	/**
	 * Copia defensiva superficial de la lista interna.
	 */
	public List<Cancion> getCanciones() {
		return new ArrayList<>(canciones);
	}

	// =========================================================================
	// EJERCICIO 2: Gestión básica y búsqueda con break
	// =========================================================================

	/**
	 * Busca una canción por código usando equals y break al encontrarla.
	 */
	public Cancion buscarCancion(String codigo) {
		Cancion res = null;
		if (codigo != null) {
			for (Cancion c : canciones) {
				if (c.getCodigo().equals(codigo)) {
					res = c;
					break;
				}
			}
		}
		return res;
	}

	/**
	 * Añade una canción si no es null y no existe otra con el mismo código.
	 */
	public Boolean agregarCancion(Cancion cancion) {
		Boolean res = false;
		if (cancion != null && buscarCancion(cancion.getCodigo()) == null) {
			canciones.add(cancion);
			res = true;
		}
		return res;
	}

	/**
	 * Elimina la canción con el código indicado usando for clásico y break.
	 */
	public Boolean eliminarCancion(String codigo) {
		Boolean res = false;
		if (codigo != null) {
			for (int i = 0; i < canciones.size(); i++) {
				if (canciones.get(i).getCodigo().equals(codigo)) {
					canciones.remove(i);
					res = true;
					break;
				}
			}
		}
		return res;
	}

	public Integer contarCanciones() {
		return canciones.size();
	}

	// =========================================================================
	// EJERCICIO 3: Consultas con bucles (filtrado, media, break, parejas)
	// =========================================================================

	public List<Cancion> obtenerFavoritas() {
		List<Cancion> res = new ArrayList<>();
		for (Cancion c : canciones) {
			if (c.getFavorita()) {
				res.add(c);
			}
		}
		return res;
	}

	public List<Cancion> obtenerPorArtista(String artista) {
		List<Cancion> res = new ArrayList<>();
		if (artista != null) {
			for (Cancion c : canciones) {
				if (c.getArtista().equalsIgnoreCase(artista)) {
					res.add(c);
				}
			}
		}
		return res;
	}

	public Double duracionMediaSegundos() {
		Double res = 0.0;
		if (!canciones.isEmpty()) {
			Integer total = 0;
			for (Cancion c : canciones) {
				total += c.getDuracionSegundos();
			}
			res = (double) total / canciones.size();
		}
		return res;
	}

	/**
	 * Devuelve true en cuanto encuentra una canción que supere 'segundos', saliendo con break.
	 */
	public Boolean hayCancionDeMasDe(Integer segundos) {
		Boolean res = false;
		if (segundos != null) {
			for (Cancion c : canciones) {
				if (c.getDuracionSegundos() > segundos) {
					res = true;
					break;
				}
			}
		}
		return res;
	}

	/**
	 * Cuenta cuántas parejas de canciones distintas suman exactamente objetivoSegundos.
	 * j = i + 1 evita auto-emparejamientos y evita contar A+B y B+A por separado.
	 */
	public Integer contarParejasConDuracion(Integer objetivoSegundos) {
		Integer res = 0;
		if (objetivoSegundos != null) {
			for (int i = 0; i < canciones.size(); i++) {
				for (int j = i + 1; j < canciones.size(); j++) {
					Integer suma = canciones.get(i).getDuracionSegundos()
							+ canciones.get(j).getDuracionSegundos();
					if (objetivoSegundos.equals(suma)) {
						res++;
					}
				}
			}
		}
		return res;
	}

	// =========================================================================
	// EJERCICIO 4: Mínimo global
	// =========================================================================

	/**
	 * Devuelve la canción más corta (menor duración).
	 * Empate -> primera registrada. Lista vacía -> null.
	 */
	public Cancion cancionMasCorta() {
		Cancion res = null;
		for (Cancion c : canciones) {
			if (res == null || c.getDuracionSegundos() < res.getDuracionSegundos()) {
				res = c;
			}
		}
		return res;
	}

	// =========================================================================
	// EJERCICIO 5: Mínimo condicional
	// =========================================================================

	/**
	 * Devuelve la canción FAVORITA con menos reproducciones.
	 * Si no hay favoritas o la lista está vacía, devuelve null.
	 */
	public Cancion cancionFavoritaMenosReproducida() {
		Cancion res = null;
		for (Cancion c : canciones) {
			if (c.getFavorita()) {
				if (res == null || c.getReproducciones() < res.getReproducciones()) {
					res = c;
				}
			}
		}
		return res;
	}

	// =========================================================================
	// EJERCICIO 6: Recursividad suma total (con método auxiliar privado)
	// =========================================================================

	public Integer sumarDuracionTotalRecursivo() {
		return sumarDuracionTotalRecursivo(0);
	}

	private Integer sumarDuracionTotalRecursivo(int i) {
		Integer res = 0;
		// Caso base: final de la lista.
		if (i == canciones.size()) {
			res = 0;
		} else {
			// Caso recursivo: duración actual + suma del resto.
			res = canciones.get(i).getDuracionSegundos() + sumarDuracionTotalRecursivo(i + 1);
		}
		return res;
	}

	// =========================================================================
	// EJERCICIO 7: Recursividad suma condicional (con método auxiliar privado)
	// =========================================================================

	public Integer sumarReproduccionesFavoritasRecursivo() {
		return sumarReproduccionesFavoritasRecursivo(0);
	}

	private Integer sumarReproduccionesFavoritasRecursivo(int i) {
		Integer res = 0;
		// Caso base: no quedan elementos por procesar.
		if (i == canciones.size()) {
			res = 0;
		} else {
			// Caso recursivo con condición: solo sumamos si la canción actual es favorita.
			if (canciones.get(i).getFavorita()) {
				res = canciones.get(i).getReproducciones() + sumarReproduccionesFavoritasRecursivo(i + 1);
			} else {
				// Aunque no sumemos, hay que seguir avanzando al siguiente índice.
				res = sumarReproduccionesFavoritasRecursivo(i + 1);
			}
		}
		return res;
	}

	// =========================================================================
	// EJERCICIO 8: Mayor racha creciente con bucles anidados
	// =========================================================================

	/**
	 * Longitud de la racha consecutiva más larga con reproducciones estrictamente crecientes.
	 * Resuelto con bucles anidados: i fija inicio, j extiende y break corta al romperse.
	 */
	public Integer mayorRachaReproduccionesCreciente() {
		Integer rachaMaxima = 0;
		for (int i = 0; i < canciones.size(); i++) {
			Integer rachaActual = 1;
			for (int j = i + 1; j < canciones.size(); j++) {
				if (canciones.get(j).getReproducciones() > canciones.get(j - 1).getReproducciones()) {
					rachaActual++;
				} else {
					break;
				}
			}
			if (rachaActual > rachaMaxima) {
				rachaMaxima = rachaActual;
			}
		}
		return rachaMaxima;
	}

	// =========================================================================
	// EJERCICIO 9: Mayor racha condicional compleja con bucles anidados
	// =========================================================================

	/**
	 * Longitud de la racha consecutiva más larga en la que TODAS las canciones son favoritas
	 * Y la duración es no decreciente (>= que la canción inmediatamente anterior de la racha).
	 * Si no hay favoritas o la lista está vacía, devuelve 0.
	 */
	public Integer mayorRachaFavoritasSinBajarDuracion() {
		Integer rachaMaxima = 0;
		for (int i = 0; i < canciones.size(); i++) {
			// Solo se puede empezar una racha válida en una canción favorita.
			if (canciones.get(i).getFavorita()) {
				Integer rachaActual = 1;
				for (int j = i + 1; j < canciones.size(); j++) {
					Cancion actual = canciones.get(j);
					Cancion anterior = canciones.get(j - 1);
					if (actual.getFavorita() && actual.getDuracionSegundos() >= anterior.getDuracionSegundos()) {
						rachaActual++;
					} else {
						// Falla el ser favorita o baja la duración: fin de la racha iniciada en i.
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
	// EJERCICIO 10 (ENGLISH): Classic for checking previous (i-1) and next (i+1)
	// =========================================================================

	/**
	 * Returns the first song whose number of plays is strictly lower than both
	 * the previous and the next song in insertion order.
	 * Returns null if no such song exists or if the playlist has fewer than 3 songs.
	 * Uses English local variable names and break when the first match is found.
	 */
	public Cancion firstLocalMinimumByPlays() {
		Cancion result = null;
		for (int i = 1; i < canciones.size() - 1; i++) {
			int previousPlays = canciones.get(i - 1).getReproducciones();
			int currentPlays = canciones.get(i).getReproducciones();
			int nextPlays = canciones.get(i + 1).getReproducciones();
			if (currentPlays < previousPlays && currentPlays < nextPlays) {
				result = canciones.get(i);
				break;
			}
		}
		return result;
	}
}
