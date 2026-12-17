package tipos;

import java.util.ArrayList;
import java.util.List;

/**
 * Clase contenedora GestorEnvios con:
 * - Gestión básica (buscar con break, agregar sin duplicados, contar, copia defensiva).
 * - 5 actividades INÉDITAS que no estaban resueltas en UD03_Simulacro, Taller,
 *   GuiaExamenUD3_POO ni Practica10EjerciciosUD3.
 * - Actividad 6: eliminación segura de un ArrayList recorriendo (1 elemento hacia
 *   delante con break + VARIOS elementos recorriendo HACIA ATRÁS sin break).
 *
 * Normas del examen respetadas:
 * - Sin streams, sin lambdas y sin continue.
 * - Un único return final por método que devuelve valor.
 * - Uso de break siempre que se puede detener antes un bucle.
 */
public class GestorEnvios {

	private final String nombre;
	private List<Envio> envios;

	public GestorEnvios(String nombre) {
		this.nombre = nombre;
		this.envios = new ArrayList<>();
	}

	public String getNombre() {
		return nombre;
	}

	/**
	 * Copia defensiva superficial para impedir modificaciones externas directas.
	 */
	public List<Envio> getEnvios() {
		return new ArrayList<>(envios);
	}

	public Integer contarEnvios() {
		return envios.size();
	}

	/**
	 * Busca un envío por código usando equals y break (RA3.c).
	 */
	public Envio buscarEnvio(String codigo) {
		Envio res = null;
		if (codigo != null) {
			for (Envio e : envios) {
				if (e.getCodigo().equals(codigo)) {
					res = e;
					break;
				}
			}
		}
		return res;
	}

	/**
	 * Agrega un envío solo si no es null y su código no existe todavía.
	 */
	public Boolean agregarEnvio(Envio envio) {
		Boolean res = false;
		if (envio != null && buscarEnvio(envio.getCodigo()) == null) {
			envios.add(envio);
			res = true;
		}
		return res;
	}

	// =========================================================================
	// ACTIVIDAD INÉDITA 1: Comprobar orden estricto ascendente (break temprano)
	// =========================================================================

	/**
	 * Comprueba si los envíos están ordenados de forma estrictamente creciente
	 * según pesoKg (cada envío pesa estrictamente más que el anterior).
	 * - Lista vacía o con 1 envío -> devuelve true.
	 * - En cuanto detecta un solo par que incumple (actual <= anterior),
	 *   pone res = false y sale del bucle con break.
	 */
	public Boolean estaOrdenadoPorPesoAscendente() {
		Boolean res = true;
		for (int i = 1; i < envios.size(); i++) {
			if (envios.get(i).getPesoKg() <= envios.get(i - 1).getPesoKg()) {
				res = false;
				break;
			}
		}
		return res;
	}

	// =========================================================================
	// ACTIVIDAD INÉDITA 2: Máximo mediante RECURSIVIDAD (sin bucles)
	// =========================================================================

	/**
	 * Devuelve el mayor coste entre todos los envíos resuelto SOLO con recursividad.
	 * - Si la lista está vacía, devuelve 0.0.
	 * - Apoyado en un método auxiliar privado con índice 'i'.
	 */
	public Double obtenerMayorCosteRecursivo() {
		Double res = 0.0;
		if (!envios.isEmpty()) {
			res = obtenerMayorCosteRecursivo(0);
		}
		return res;
	}

	/**
	 * Auxiliar privado recursivo (solo se llama cuando la lista NO está vacía).
	 * Traza con costes [12.0, 35.0, 20.0]:
	 * - i = 0 -> compara 12.0 con rec(1)
	 * - i = 1 -> compara 35.0 con rec(2)
	 * - i = 2 (caso base, último índice) -> devuelve 20.0
	 * Al volver: max(35.0, 20.0) = 35.0 -> max(12.0, 35.0) = 35.0.
	 */
	private Double obtenerMayorCosteRecursivo(int i) {
		Double res = 0.0;
		// Caso base: estamos en el último elemento de la lista.
		if (i == envios.size() - 1) {
			res = envios.get(i).getCoste();
		} else {
			// Caso recursivo: obtenemos el máximo del resto y lo comparamos con el actual.
			Double costeActual = envios.get(i).getCoste();
			Double mayorDelResto = obtenerMayorCosteRecursivo(i + 1);
			if (costeActual >= mayorDelResto) {
				res = costeActual;
			} else {
				res = mayorDelResto;
			}
		}
		return res;
	}

	// =========================================================================
	// ACTIVIDAD INÉDITA 3: Detectar duplicados (doble bucle + doble corte)
	// =========================================================================

	/**
	 * Comprueba si existen dos envíos distintos que vayan al mismo destino
	 * (ignorando mayúsculas/minúsculas y espacios al principio/final).
	 * - j empieza en i + 1 para no comparar un envío consigo mismo ni repetir pares.
	 * - Cuando encuentra un destino repetido: res = true y break sale del bucle interno;
	 *   la condición (!res) del bucle externo detiene también el externo sin usar etiquetas.
	 */
	public Boolean hayDestinosRepetidos() {
		Boolean res = false;
		for (int i = 0; i < envios.size() && !res; i++) {
			String destinoI = envios.get(i).getDestino().trim();
			for (int j = i + 1; j < envios.size(); j++) {
				String destinoJ = envios.get(j).getDestino().trim();
				if (destinoI.equalsIgnoreCase(destinoJ)) {
					res = true;
					break;
				}
			}
		}
		return res;
	}

	// =========================================================================
	// ACTIVIDAD INÉDITA 4: Mayor suma en una ventana fija de k consecutivos
	// =========================================================================

	/**
	 * Devuelve la mayor suma de costes entre todos los grupos de 'k' envíos consecutivos.
	 * No ordena la lista ni salta elementos.
	 * - Si k es null, <= 0 o mayor que el tamaño de la lista, devuelve 0.0.
	 * - Ejemplo: costes [10, 50, 20, 40, 15], k = 3:
	 *   ventanas -> [10+50+20]=80, [50+20+40]=110, [20+40+15]=75 -> devuelve 110.0.
	 */
	public Double mayorSumaCosteEnVentana(Integer k) {
		Double mejorSuma = 0.0;
		if (k != null && k > 0 && k <= envios.size()) {
			Boolean primeraVentana = true;
			// Última posición de inicio válida: envios.size() - k.
			for (int i = 0; i <= envios.size() - k; i++) {
				Double sumaActual = 0.0;
				for (int j = i; j < i + k; j++) {
					sumaActual += envios.get(j).getCoste();
				}
				// Inicializamos con la primera ventana para no depender de números mágicos.
				if (primeraVentana || sumaActual > mejorSuma) {
					mejorSuma = sumaActual;
					primeraVentana = false;
				}
			}
		}
		return mejorSuma;
	}

	// =========================================================================
	// ACTIVIDAD INÉDITA 5 (ENGLISH): Plateau detection (classic for i=1..size-2)
	// =========================================================================

	/**
	 * Returns true if there are three consecutive shipments with the exact same
	 * weight (pesoKg) in insertion order (a "plateau").
	 * - Returns false if the list has fewer than 3 shipments or no plateau exists.
	 * - Uses English local variable names, classic for (i = 1; i < size - 1; i++),
	 *   and stops immediately with break when found.
	 * - Compares Double wrapper objects with .equals(...) instead of ==.
	 *   (Note: Double.compare(a, b) == 0 is also safe and treats -0.0 and 0.0 as equal.)
	 */
	public Boolean hasPlateau() {
		Boolean result = false;
		for (int i = 1; i < envios.size() - 1; i++) {
			Double previousWeight = envios.get(i - 1).getPesoKg();
			Double currentWeight = envios.get(i).getPesoKg();
			Double nextWeight = envios.get(i + 1).getPesoKg();
			if (currentWeight.equals(previousWeight) && currentWeight.equals(nextWeight)) {
				result = true;
				break;
			}
		}
		return result;
	}

	// =========================================================================
	// ACTIVIDAD 6: ELIMINAR DE UN ARRAYLIST RECORRIENDO (1 elemento y VARIOS)
	// =========================================================================

	/**
	 * CASO 1: Eliminar UN único envío por código.
	 * - Usamos for clásico (NUNCA for-each, que lanza ConcurrentModificationException).
	 * - Como el código es único, en cuanto lo borramos ponemos res = true y salimos con break.
	 */
	public Boolean eliminarEnvioPorCodigo(String codigo) {
		Boolean res = false;
		if (codigo != null) {
			for (int i = 0; i < envios.size(); i++) {
				if (envios.get(i).getCodigo().equals(codigo)) {
					envios.remove(i);
					res = true;
					break;
				}
			}
		}
		return res;
	}

	/**
	 * CASO 2: Eliminar VARIOS envíos (todos los que ya están entregados).
	 * Devuelve cuántos envíos se han eliminado.
	 *
	 * ¿POR QUÉ RECORREMOS HACIA ATRÁS (desde envios.size() - 1 hasta 0)?
	 * - Si usas for-each -> lanza ConcurrentModificationException.
	 * - Si usas for hacia delante (i = 0; i < size; i++) -> al borrar el índice 'i',
	 *   el elemento 'i + 1' cae a la posición 'i', pero luego el bucle ejecuta i++
	 *   y se SALTA sin revisar ese elemento desplazado (falla con dos entregados seguidos!).
	 * - Si recorres HACIA ATRÁS -> al borrar 'i', solo se desplazan elementos a la
	 *   derecha que YA has revisado, así que jamás te saltas ninguno.
	 * - NO usamos break porque queremos eliminar TODOS los que cumplan la condición.
	 */
	public Integer eliminarEntregados() {
		Integer eliminados = 0;
		for (int i = envios.size() - 1; i >= 0; i--) {
			if (envios.get(i).getEntregado()) {
				envios.remove(i);
				eliminados++;
			}
		}
		return eliminados;
	}
}
