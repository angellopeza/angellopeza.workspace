package tipos;

import java.util.ArrayList;
import java.util.List;

public class Taller {

	private final String nombre;
	private List<Coche> listaCoches;

	public Taller(String nombre) {
		if (nombre == null || nombre.isBlank()) {
			throw new IllegalArgumentException("El nombre del taller no puede ser nulo ni estar vacío.");
		}
		this.nombre = nombre;
		this.listaCoches = new ArrayList<>();
	}

	public List<Coche> getCoches() {
		return new ArrayList<>(listaCoches);
	}

	public String getNombre() {
		return nombre;
	}

	@Override
	public String toString() {
		return "Taller [nombre=" + nombre + ", coches=" + listaCoches + "]";
	}

	public boolean anadirCoche(Coche cocheAnadir) {
		if (cocheAnadir == null || listaCoches.contains(cocheAnadir)) {
			return false;
		}
		return listaCoches.add(cocheAnadir);
	}

	public Coche buscarPorMatricula(String matricula) {

		if (matricula != null) {
			for (Coche coche : listaCoches) {

				if (coche.getMatricula().equalsIgnoreCase(matricula)) {
					return coche;
				}
			}
		}

		return null;

	}

	public Boolean eliminarPorMatricula(String matricula) {

		Coche borrarCoche = buscarPorMatricula(matricula);

		if (borrarCoche != null) {
			listaCoches.remove(borrarCoche);
			return true;
		}

		return false;

	}

	public Integer contarCoches() {
		return listaCoches.size();
	}

	public List<Coche> filtrarPorEstado(Estado estadoBuscado) {

		List<Coche> listaCochesFiltrado = new ArrayList<>();

		for (Coche coche : listaCoches) {

			if (coche.getEstado() == estadoBuscado) {

				listaCochesFiltrado.add(coche);
			}

		}

		return listaCochesFiltrado;

	}

	public Coche obtenerCocheMayorPrecio() {
		if (listaCoches.isEmpty()) {
			return null;
		}

		Coche resultado = listaCoches.get(0);

		for (Coche coche : listaCoches) {
			if (coche.getPrecioEstimado() > resultado.getPrecioEstimado()) {
				resultado = coche;
			}
		}

		return resultado;
	}

	public Double calcularMediaPrecio() {
		if (listaCoches.isEmpty()) {
			return 0.0;
		}

		double suma = 0.0;

		for (Coche coche : listaCoches) {
			suma += coche.getPrecioEstimado();
		}

		return suma / listaCoches.size();
	}

	public Integer contarCochesPorEstado(Estado estadoBuscado) {
		Integer cont = 0;

		for (Coche coche : listaCoches) {
			if (coche.getEstado() == estadoBuscado) {
				cont++;
			}
		}

		return cont;
	}

	public void mostrarGrafica(Double x) {

		for (Coche coche : listaCoches) {
			System.out.print(coche.getMatricula() + "---->");
			for (int i = 0; i < coche.getPrecioEstimado() / x; i++) {
				System.out.print("[]");
			}
			System.out.println("");
		}

	}

	public Double precioMasCaro(String marca) {

		Double precioFinal = 0.0;

		for (Coche coche : listaCoches) {

			if (coche.getMarca().equalsIgnoreCase(marca)) {
				if (coche.getPrecioEstimado() > precioFinal) {
					precioFinal = coche.getPrecioEstimado();
				}
			}

		}

		return precioFinal;

	}

	public Coche primerCocheQueLlegueAlPrecio(Double precio) {

		Coche c = null;

		for (Coche coche : listaCoches) {
			if (coche.getPrecioEstimado() >= precio) {
				c = coche;
				break;
			}
		}

		return c;
	}

	public Double sumaPreciosRecursiva() {
		return auxiliar(listaCoches.size() - 1);
	}

	private Double auxiliar(Integer N) {

		Double res = 0.0;

		if (N < 0) {
			res = 0.0;
		} else {
			Coche coche = listaCoches.get(N);
			res = coche.getPrecioEstimado() + auxiliar(N - 1);
		}

		return res;

	}

	public Boolean esCasiCreciente(Integer n) {

		Boolean res = true;

		Integer cont = 0;

		for (int i = 1; i < listaCoches.size(); i++) {
			if (listaCoches.get(i - 1).getPrecioEstimado() < listaCoches.get(i).getPrecioEstimado()) {
				cont++;
			}
			if (cont >= n) {
				res = false;
				break;
			}
		}

		return res;
	}

	public Integer primeraVentanaObjetivo(Double ventana, Integer grupoDeCoches) {

		Integer res = -1;

		// Bucle externo: recorre la posición donde empieza cada ventana
		for (int i = 0; i + grupoDeCoches <= listaCoches.size(); i++) {
			Double cont = 0.0;
			// Bucle interno: suma los precios de los coches de la ventana
			for (int j = i; j < i + grupoDeCoches; j++) {
				cont += listaCoches.get(j).getPrecioEstimado();
			}
			// Si la suma alcanza el objetivo, guardamos la posición y salimos
			if (cont >= ventana) {
				res = i;
				break;
			}
		}

		return res;
	}

	public Boolean alternarArregladoAveriado() {

		for (int i = 1; i < listaCoches.size(); i++) {
			if (listaCoches.get(i - 1).getEstado() == listaCoches.get(i).getEstado()) {
				return false;
			}
		}

		return true;
	}

}