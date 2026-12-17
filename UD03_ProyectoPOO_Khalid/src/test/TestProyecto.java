package test;

import java.util.List;

import tipos.Coche;
import tipos.Estado;
import tipos.Taller;

public class TestProyecto {

	public static void main(String[] args) {

		// ===== P1 =====
		System.out.println("========== P1. CREACIÓN DE TALLER Y COCHES ==========");
		Taller t = new Taller("Juanito Reparaciones");
		Coche c1 = new Coche("se0859d", "DACIA", "SANDERO", 150.0, Estado.ARREGLADO);
		Coche c2 = new Coche("se1234f", "SEAT", "IBIZA", 800.0, Estado.ARREGLADO);
		Coche c3 = new Coche("se2345g", "RENAULT", "CLIO", 450.0, Estado.AVERIADO);
		Coche c4 = new Coche("se3456h", "FORD", "FOCUS", 1200.0, Estado.AVERIADO);
		Coche c5 = new Coche("se4567j", "OPEL", "CORSA", 300.0, Estado.ARREGLADO);
		Coche c6 = new Coche("se5678k", "VOLKSWAGEN", "GOLF", 1500.0, Estado.AVERIADO);
		System.out.println("Coches creados: 6");

		// ===== P2 =====
		System.out.println("\n========== P2. AGREGAR, REPETIDO Y NULL ==========");
		System.out.println("c1: " + t.anadirCoche(c1)); // true
		System.out.println("c2: " + t.anadirCoche(c2)); // true
		System.out.println("c3: " + t.anadirCoche(c3)); // true
		System.out.println("c4: " + t.anadirCoche(c4)); // true
		System.out.println("c5: " + t.anadirCoche(c5)); // true
		System.out.println("c6: " + t.anadirCoche(c6)); // true
		System.out.println("Repetido: " + t.anadirCoche(c1)); // esperado false
		System.out.println("Null: " + t.anadirCoche(null)); // esperado false
		System.out.println("Total: " + t.contarCoches()); // esperado 6

		// ===== P3 =====
		System.out.println("\n========== P3. BUSCAR ==========");
		Coche encontrado = t.buscarPorMatricula("se1234f");
		System.out.println(encontrado != null ? "Encontrado: " + encontrado : "No encontrado");
		Coche noExiste = t.buscarPorMatricula("xx0000x");
		System.out.println(noExiste != null ? "Encontrado: " + noExiste : "No encontrado (null)");

		// ===== P4 =====
		System.out.println("\n========== P4. ELIMINAR ==========");
		System.out.println("Eliminar se2345g: " + t.eliminarPorMatricula("se2345g")); // true
		System.out.println("Eliminar otra vez: " + t.eliminarPorMatricula("se2345g")); // false
		System.out.println("Quedan: " + t.contarCoches()); // esperado 5
		t.anadirCoche(c3); // lo devolvemos para seguir probando

		// ===== P5 =====
		System.out.println("\n========== P5. FILTRAR POR ESTADO ==========");
		System.out.println("AVERIADO: " + t.filtrarPorEstado(Estado.AVERIADO).size()); // esperado 3
		Taller soloArreglados = new Taller("Auxiliar");
		soloArreglados.anadirCoche(c1);
		System.out.println("AVERIADO sin coincidencias: " + soloArreglados.filtrarPorEstado(Estado.AVERIADO)); // []

		// ===== P6 =====
		System.out.println("\n========== P6. MAYOR, MEDIA Y OPERACIÓN ESPECÍFICA ==========");
		System.out.println("Más caro: " + t.obtenerCocheMayorPrecio()); // c6 (1500)
		System.out.println("Media: " + t.calcularMediaPrecio());
		System.out.println("Averiados: " + t.contarCochesPorEstado(Estado.AVERIADO));
		Taller vacio = new Taller("Vacío");
		System.out.println("Vacío -> mayor: " + vacio.obtenerCocheMayorPrecio()); // null
		System.out.println("Vacío -> media: " + vacio.calcularMediaPrecio()); // 0.0
		System.out.println("Vacío -> averiados: " + vacio.contarCochesPorEstado(Estado.AVERIADO)); // 0

		// ===== P7 =====
		System.out.println("\n========== P7. COMPORTAMIENTO Y VALOR INVÁLIDO ==========");
		System.out.println("Antes: " + c4.getEstado()); // AVERIADO
		System.out.println("reparar(): " + c4.reparar()); // true
		System.out.println("Después: " + c4.getEstado()); // ARREGLADO
		System.out.println("reparar() otra vez: " + c4.reparar()); // false
		try {
			c4.setPrecioEstimado(-50.0);
			System.out.println("ERROR: no debería llegar aquí");
		} catch (IllegalArgumentException e) {
			System.out.println("Valor inválido controlado: " + e.getMessage());
		}

		// ===== EXTRA: gráfica =====
		System.out.println("\n========== EXTRA. GRÁFICA (1 [] = 100 euros) ==========");
		t.mostrarGrafica(100.0);

		// ===== EXTRA: métodos del examen UD2 =====
		System.out.println("\n=== EXTRA. SUMA RECURSIVA ===");
		System.out.println("Suma: " + t.sumaPreciosRecursiva()); // esperado 4400.0
		System.out.println("Vacío: " + vacio.sumaPreciosRecursiva()); // esperado 0.0

		System.out.println("\n=== EXTRA. PRIMER COCHE QUE LLEGA AL PRECIO ===");
		System.out.println("Precio 1000: " + t.primerCocheQueLlegueAlPrecio(1000.0)); // c4 (1200)
		System.out.println("Precio 9999: " + t.primerCocheQueLlegueAlPrecio(9999.0)); // null

		System.out.println("\n========== EXTRA. VENTANA ==========");
		// Precios: 150, 800, 450, 1200, 300, 1500. Grupo de 2 y objetivo 1500
		// Entrada (1500, 2) -> esperado 2 (450 + 1200 = 1650)
		System.out.println("Con coincidencia: " + t.primeraVentanaObjetivo(1500.0, 2));
		// Entrada (9999, 2) -> esperado -1
		System.out.println("Sin coincidencia: " + t.primeraVentanaObjetivo(9999.0, 2));

		System.out.println("\n========== EXTRA. CASI CRECIENTE ==========");
		// Precios: 150, 800, 450, 1200, 300, 1500 -> 2 rupturas -> esperado false
		System.out.println("Con 2 rupturas: " + t.esCasiCreciente(2));
		// Lista vacía -> esperado true
		System.out.println("Vacío: " + vacio.esCasiCreciente(2));

		System.out.println("\n========== EXTRA. ALTERNAN ESTADOS ==========");
		Taller alterno = new Taller("Alterno");
		alterno.anadirCoche(c1); // ARREGLADO
		alterno.anadirCoche(c6); // AVERIADO
		System.out.println("Alternan: " + alterno.alternarArregladoAveriado()); // true
		System.out.println("No alternan: " + t.alternarArregladoAveriado()); // false
		
		// ===== EXTRA. CLASIFICAR PRECIO =====
		System.out.println("\n========== EXTRA. CLASIFICAR PRECIO ==========");
		Coche a = new Coche("aa1111a", "SEAT", "LEON", 500.0, Estado.ARREGLADO);
		Coche b = new Coche("bb2222b", "FORD", "KA", 500.0, Estado.ARREGLADO);
		Coche c = new Coche("cc3333c", "OPEL", "ASTRA", 500.0, Estado.AVERIADO);
		Coche d = new Coche("dd4444d", "AUDI", "A3", 900.0, Estado.AVERIADO);
		Coche e = new Coche("ee5555e", "BMW", "X1", 1300.0, Estado.AVERIADO);

		// Entrada (500, 500, 500) -> esperado "Tiene el mismo precio"
		System.out.println("Todos iguales: " + a.clasificarPrecio(b, c));
		// Entrada (500, 500, 900) -> esperado "Dos coches tienen el mismo precio"
		System.out.println("Dos iguales: " + a.clasificarPrecio(b, d));
		// Entrada (500, 900, 1300) -> esperado "Ninguno tiene el mismo precio"
		System.out.println("Todos distintos: " + a.clasificarPrecio(d, e));
		// Entrada (500, null, 900) -> esperado "INVALIDO"
		System.out.println("Con null: " + a.clasificarPrecio(null, d));
		// ===== EXTRA. CASI CRECIENTE (pruebas propias) =====
		System.out.println("\n========== EXTRA. CASI CRECIENTE (pruebas propias) ==========");

		// Prueba 1: precios 100, 300, 200, 400 -> 1 ruptura (300 -> 200) -> esperado true
		Taller tallerUno = new Taller("Prueba uno");
		tallerUno.anadirCoche(new Coche("p1111aa", "SEAT", "LEON", 100.0, Estado.ARREGLADO));
		tallerUno.anadirCoche(new Coche("p2222bb", "FORD", "KA", 300.0, Estado.ARREGLADO));
		tallerUno.anadirCoche(new Coche("p3333cc", "OPEL", "ASTRA", 200.0, Estado.ARREGLADO));
		tallerUno.anadirCoche(new Coche("p4444dd", "AUDI", "A3", 400.0, Estado.ARREGLADO));
		System.out.println("1 ruptura: " + tallerUno.esCasiCreciente(2));

		// Prueba 2: precios 500, 400, 300 -> 2 rupturas -> esperado false
		Taller tallerDos = new Taller("Prueba dos");
		tallerDos.anadirCoche(new Coche("q1111aa", "SEAT", "LEON", 500.0, Estado.ARREGLADO));
		tallerDos.anadirCoche(new Coche("q2222bb", "FORD", "KA", 400.0, Estado.ARREGLADO));
		tallerDos.anadirCoche(new Coche("q3333cc", "OPEL", "ASTRA", 300.0, Estado.ARREGLADO));
		System.out.println("2 rupturas: " + tallerDos.esCasiCreciente(2));
	}
}