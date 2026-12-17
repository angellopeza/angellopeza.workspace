package test;

import tipos.Biblioteca;
import tipos.Libro;

/**
 * Clase de pruebas del proyecto guía (paquete 'test', separado de 'tipos',
 * respetando la estructura oficial del enunciado del simulacro).
 */
public class TestGuiaExamen {

	public static void main(String[] args) {
		// =====================================================================
		// PRUEBAS PREGUNTA 1: Clase Libro
		// =====================================================================
		System.out.println("=== PREGUNTA 1: Clase Libro ===");
		Libro l1 = new Libro("ISBN-01", "El Quijote", 500);
		Libro l2 = new Libro("ISBN-02", "Cien años", 400, 100, false);
		Libro l3 = new Libro("ISBN-03", "Ficciones", 200, 200, false);
		Libro l4 = new Libro("ISBN-04", "Dune", 600, 0, true);

		System.out.println("Inicial l1: " + l1);
		l1.leer(150);
		System.out.println("l1 tras leer(150): " + l1.getPaginasLeidas() + " (esperado: 150)");
		l1.leer(-20);
		System.out.println("l1 tras leer(-20): " + l1.getPaginasLeidas() + " (esperado: 150)");
		l1.leer(999);
		System.out.println("l1 tras leer(999): " + l1.getPaginasLeidas() + " (esperado: 500)");
		System.out.println("l1 porcentaje: " + l1.getPorcentajeLeido() + "% (esperado: 100.0%)");
		System.out.println("l1 terminado: " + l1.estaTerminado() + " (esperado: true)");

		l4.leer(50); // está prestado -> no debe avanzar
		System.out.println("l4 (prestado) tras leer(50): " + l4.getPaginasLeidas() + " (esperado: 0)");
		l4.devolver();
		l4.leer(60);
		System.out.println("l4 tras devolver y leer(60): " + l4.getPaginasLeidas() + " (esperado: 60)");
		l4.prestar(); // volvemos a dejarlo prestado para las pruebas posteriores

		Libro l1Clon = new Libro("ISBN-01", "Otro título", 999);
		System.out.println("l1 == l1Clon: " + (l1 == l1Clon) + " (esperado: false)");
		System.out.println("l1.equals(l1Clon): " + l1.equals(l1Clon) + " (esperado: true)");
		System.out.println("l1.equals(l2): " + l1.equals(l2) + " (esperado: false)");

		// =====================================================================
		// PRUEBAS PREGUNTA 2: Gestión básica y bucles con break
		// =====================================================================
		System.out.println("\n=== PREGUNTA 2: Gestión básica ===");
		Biblioteca bib = new Biblioteca("Biblioteca Nervión");
		System.out.println("Añadir l1: " + bib.agregarLibro(l1) + " (esperado: true)");
		System.out.println("Añadir l2: " + bib.agregarLibro(l2) + " (esperado: true)");
		System.out.println("Añadir l3: " + bib.agregarLibro(l3) + " (esperado: true)");
		System.out.println("Añadir l4: " + bib.agregarLibro(l4) + " (esperado: true)");
		System.out.println("Añadir duplicado l1Clon: " + bib.agregarLibro(l1Clon) + " (esperado: false)");
		System.out.println("Añadir null: " + bib.agregarLibro(null) + " (esperado: false)");
		System.out.println("Total libros: " + bib.contarLibros() + " (esperado: 4)");
		System.out.println("Buscar ISBN-02: " + bib.buscarLibro("ISBN-02").getTitulo() + " (esperado: Cien años)");
		System.out.println("Buscar ISBN-99: " + bib.buscarLibro("ISBN-99") + " (esperado: null)");
		System.out.println("Buscar null: " + bib.buscarLibro(null) + " (esperado: null)");
		System.out.println("Disponibles: " + bib.obtenerDisponibles().size() + " (esperado: 3)");
		System.out.println("Total páginas: " + bib.totalPaginas() + " (esperado: 1700)");

		// Prueba de copia defensiva
		bib.getLibros().clear();
		System.out.println("Tras clear() externo, siguen quedando: " + bib.contarLibros() + " (esperado: 4)");

		// =====================================================================
		// PRUEBAS PREGUNTA 3: Consultas avanzadas y parejas
		// =====================================================================
		System.out.println("\n=== PREGUNTA 3: Consultas y parejas ===");
		System.out.println("Libros >= 400 págs: " + bib.obtenerLibrosLargos(400).size() + " (esperado: 3)");
		System.out.println("¿Sin leer > 100 págs?: " + bib.existeLibroSinLeerConMasDe(100) + " (esperado: false)");
		bib.agregarLibro(new Libro("ISBN-05", "La Fundación", 300));
		System.out.println("¿Sin leer > 250 págs?: " + bib.existeLibroSinLeerConMasDe(250) + " (esperado: true)");
		System.out.println("Índice de 'ficciones': " + bib.buscarIndicePorTitulo("ficciones") + " (esperado: 2)");
		System.out.println("Índice de 'No existe': " + bib.buscarIndicePorTitulo("No existe") + " (esperado: -1)");
		System.out.println("Media páginas: " + bib.mediaPaginas() + " (esperado: 400.0)");
		// Páginas actuales: [500, 400, 200, 600, 300] -> suman 900: (500+400) y (600+300) = 2 parejas
		System.out.println("Parejas que suman 900: " + bib.contarParejasQueSuman(900) + " (esperado: 2)");
		System.out.println("Eliminar ISBN-05: " + bib.eliminarLibro("ISBN-05") + " (esperado: true)");
		System.out.println("Eliminar ISBN-05 otra vez: " + bib.eliminarLibro("ISBN-05") + " (esperado: false)");

		// =====================================================================
		// PRUEBAS PREGUNTA 4 (ENGLISH): firstLocalMinimum()
		// =====================================================================
		System.out.println("\n=== PREGUNTA 4 (EN): firstLocalMinimum ===");
		// Páginas actuales: [500, 400, 200, 600] -> 200 < 400 y 200 < 600 -> Ficciones (ISBN-03)
		System.out.println("Valle en bib: " + bib.firstLocalMinimum().getTitulo() + " (esperado: Ficciones)");

		Biblioteca sinValle = new Biblioteca("Sin Valle");
		sinValle.agregarLibro(new Libro("A1", "Uno", 100));
		sinValle.agregarLibro(new Libro("A2", "Dos", 200));
		sinValle.agregarLibro(new Libro("A3", "Tres", 300));
		System.out.println("Creciente sin valle: " + sinValle.firstLocalMinimum() + " (esperado: null)");

		Biblioteca empateValle = new Biblioteca("Empate");
		empateValle.agregarLibro(new Libro("E1", "Uno", 300));
		empateValle.agregarLibro(new Libro("E2", "Dos", 100));
		empateValle.agregarLibro(new Libro("E3", "Tres", 100));
		empateValle.agregarLibro(new Libro("E4", "Cuatro", 300));
		System.out.println("Empate (no estricto): " + empateValle.firstLocalMinimum() + " (esperado: null)");

		Biblioteca dosLibros = new Biblioteca("Dos");
		dosLibros.agregarLibro(new Libro("D1", "Uno", 100));
		dosLibros.agregarLibro(new Libro("D2", "Dos", 50));
		System.out.println("Menos de 3 libros: " + dosLibros.firstLocalMinimum() + " (esperado: null)");

		// =====================================================================
		// PRUEBAS PREGUNTA 5: Recursividad suma
		// =====================================================================
		System.out.println("\n=== PREGUNTA 5: Recursividad suma ===");
		// Páginas leídas en bib: 500 + 100 + 200 + 60 = 860
		System.out.println("Suma leídas en bib: " + bib.sumarPaginasLeidasRecursivo() + " (esperado: 860)");
		Biblioteca vacia = new Biblioteca("Vacía");
		System.out.println("Suma leídas en vacía: " + vacia.sumarPaginasLeidasRecursivo() + " (esperado: 0)");

		// =====================================================================
		// PRUEBAS PREGUNTA 6: Mayor racha con bucles anidados
		// =====================================================================
		System.out.println("\n=== PREGUNTA 6: Mayor racha anidada ===");
		Biblioteca rachas = new Biblioteca("Pruebas Rachas");
		// Páginas: [200, 300, 100, 150, 250, 400, 120] -> mejor racha: [100, 150, 250, 400] (long. 4)
		// Prestados: false, false, false, TRUE (rompe racha disp.), false, false, false
		rachas.agregarLibro(new Libro("R1", "L1", 200, 0, false));
		rachas.agregarLibro(new Libro("R2", "L2", 300, 0, false));
		rachas.agregarLibro(new Libro("R3", "L3", 100, 0, false));
		rachas.agregarLibro(new Libro("R4", "L4", 150, 0, true));
		rachas.agregarLibro(new Libro("R5", "L5", 250, 0, false));
		rachas.agregarLibro(new Libro("R6", "L6", 400, 0, false));
		rachas.agregarLibro(new Libro("R7", "L7", 120, 0, false));
		System.out.println("Racha creciente (anidada): " + rachas.mayorRachaCrecienteAnidada() + " (esperado: 4)");
		// Rachas disponibles crecientes: [200,300] (2), [100] (1), [250,400] (2), [120] (1) -> 2
		System.out.println("Racha disponibles creciente: " + rachas.mayorRachaDisponiblesCreciente() + " (esperado: 2)");
		System.out.println("Racha vacía: " + vacia.mayorRachaCrecienteAnidada() + " (esperado: 0)");

		Biblioteca uno = new Biblioteca("Uno");
		uno.agregarLibro(new Libro("U1", "Solo", 180));
		System.out.println("Racha 1 libro: " + uno.mayorRachaCrecienteAnidada() + " (esperado: 1)");

		Biblioteca rachaAlFinal = new Biblioteca("Al final");
		// [300, 200, 100, 150, 250] -> mejor racha al final: [100, 150, 250] (long. 3)
		rachaAlFinal.agregarLibro(new Libro("F1", "A", 300));
		rachaAlFinal.agregarLibro(new Libro("F2", "B", 200));
		rachaAlFinal.agregarLibro(new Libro("F3", "C", 100));
		rachaAlFinal.agregarLibro(new Libro("F4", "D", 150));
		rachaAlFinal.agregarLibro(new Libro("F5", "E", 250));
		System.out.println("Racha al final: " + rachaAlFinal.mayorRachaCrecienteAnidada() + " (esperado: 3)");

		// =====================================================================
		// PRUEBAS PREGUNTA 7: Mínimos (simple y condicional)
		// =====================================================================
		System.out.println("\n=== PREGUNTA 7: Mínimos ===");
		Biblioteca minimos = new Biblioteca("Mínimos");
		minimos.agregarLibro(new Libro("M1", "Prestado Corto", 80, 0, true));
		minimos.agregarLibro(new Libro("M2", "Disponible A", 150, 0, false));
		minimos.agregarLibro(new Libro("M3", "Empate Disponible B", 150, 0, false));
		minimos.agregarLibro(new Libro("M4", "Largo", 400, 0, false));
		System.out.println("Mínimo global: " + minimos.libroConMenosPaginas().getTitulo() + " (esperado: Prestado Corto)");
		System.out.println("Mínimo disponible (desempate primero): " + minimos.libroDisponibleMasCorto().getTitulo() + " (esperado: Disponible A)");
		System.out.println("Mínimo en vacía: " + vacia.libroConMenosPaginas() + " (esperado: null)");

		Biblioteca todosPrestados = new Biblioteca("Todos prestados");
		todosPrestados.agregarLibro(new Libro("T1", "Solo prestado", 90, 0, true));
		System.out.println("Mínimo disponible cuando todos prestados: " + todosPrestados.libroDisponibleMasCorto() + " (esperado: null)");
	}
}
