package test;

import tipos.Cancion;
import tipos.Playlist;

/**
 * Banco de pruebas completo para los 10 ejercicios de Practica10EjerciciosUD3.
 */
public class TestPractica10 {

	public static void main(String[] args) {
		// ---- EJERCICIO 1: Cancion ----
		System.out.println("=== EJERCICIO 1: Cancion ===");
		Cancion c1 = new Cancion("C01", "Amanecer", "Luna", 180, 50, true);
		Cancion c2 = new Cancion("C02", "Viento", "Sol", 240, 20, false);
		Cancion c3 = new Cancion("C03", "Noche", "Luna", 120, 10, true);
		Cancion c4 = new Cancion("C04", "Mar", "Brisa", 300, 40, true);
		Cancion c5 = new Cancion("C05", "Cielo", "Sol", 180, 80, true);

		Cancion nueva = new Cancion("C06", "Demo", "Nadie", 90);
		nueva.reproducir();
		nueva.reproducirVarias(4);
		nueva.reproducirVarias(-10); // ignorado
		System.out.println("Demo plays: " + nueva.getReproducciones() + " (esperado: 5)");
		System.out.println("Demo min: " + nueva.getDuracionMinutos() + " (esperado: 1.5)");
		System.out.println("c2 esLarga(240): " + c2.esLarga() + " (esperado: true)");
		Cancion clon = new Cancion("C01", "Otro", "Otro", 999);
		System.out.println("c1.equals(clon): " + c1.equals(clon) + " (esperado: true)");

		// ---- EJERCICIO 2: Gestión básica ----
		System.out.println("\n=== EJERCICIO 2: Gestión básica ===");
		Playlist pl = new Playlist("Mix Estudio");
		System.out.println("Add c1: " + pl.agregarCancion(c1) + " (esperado: true)");
		pl.agregarCancion(c2);
		pl.agregarCancion(c3);
		pl.agregarCancion(c4);
		pl.agregarCancion(c5);
		System.out.println("Add duplicado C01: " + pl.agregarCancion(clon) + " (esperado: false)");
		System.out.println("Contar: " + pl.contarCanciones() + " (esperado: 5)");
		System.out.println("Buscar C03: " + pl.buscarCancion("C03").getTitulo() + " (esperado: Noche)");
		System.out.println("Buscar C99: " + pl.buscarCancion("C99") + " (esperado: null)");
		pl.agregarCancion(nueva);
		System.out.println("Eliminar C06: " + pl.eliminarCancion("C06") + " (esperado: true)");
		System.out.println("Eliminar C06 otra vez: " + pl.eliminarCancion("C06") + " (esperado: false)");

		// ---- EJERCICIO 3: Consultas con bucles ----
		System.out.println("\n=== EJERCICIO 3: Consultas ===");
		System.out.println("Favoritas: " + pl.obtenerFavoritas().size() + " (esperado: 4)");
		System.out.println("De 'luna': " + pl.obtenerPorArtista("luna").size() + " (esperado: 2)");
		// Duraciones: [180, 240, 120, 300, 180] -> suma = 1020 -> media = 204.0
		System.out.println("Duración media: " + pl.duracionMediaSegundos() + " (esperado: 204.0)");
		System.out.println("¿Alguna > 250 s?: " + pl.hayCancionDeMasDe(250) + " (esperado: true)");
		System.out.println("¿Alguna > 400 s?: " + pl.hayCancionDeMasDe(400) + " (esperado: false)");
		// Parejas que suman 360: (C01:180 + C05:180) = 1 pareja; suman 420: (180+240), (120+300), (240+180) = 3 parejas
		System.out.println("Parejas suman 420: " + pl.contarParejasConDuracion(420) + " (esperado: 3)");

		// ---- EJERCICIO 4: Mínimo global ----
		System.out.println("\n=== EJERCICIO 4: Mínimo global ===");
		System.out.println("Más corta: " + pl.cancionMasCorta().getTitulo() + " (esperado: Noche)");
		Playlist vacia = new Playlist("Vacía");
		System.out.println("Más corta en vacía: " + vacia.cancionMasCorta() + " (esperado: null)");

		// ---- EJERCICIO 5: Mínimo condicional ----
		System.out.println("\n=== EJERCICIO 5: Mínimo condicional ===");
		Playlist minFav = new Playlist("Min Fav");
		minFav.agregarCancion(new Cancion("F1", "NoFav Poco", "A", 150, 2, false));
		minFav.agregarCancion(new Cancion("F2", "Fav A", "B", 180, 15, true));
		minFav.agregarCancion(new Cancion("F3", "Fav B Empate", "C", 200, 15, true));
		minFav.agregarCancion(new Cancion("F4", "Fav Mucho", "D", 210, 90, true));
		System.out.println("Fav menos reproducida: " + minFav.cancionFavoritaMenosReproducida().getTitulo() + " (esperado: Fav A)");

		Playlist sinFav = new Playlist("Sin Fav");
		sinFav.agregarCancion(new Cancion("S1", "Normal", "A", 100, 5, false));
		System.out.println("Sin favoritas: " + sinFav.cancionFavoritaMenosReproducida() + " (esperado: null)");

		// ---- EJERCICIO 6: Recursividad suma total ----
		System.out.println("\n=== EJERCICIO 6: Recursividad suma total ===");
		// Duraciones en pl: 180+240+120+300+180 = 1020
		System.out.println("Suma duración total: " + pl.sumarDuracionTotalRecursivo() + " (esperado: 1020)");
		System.out.println("Suma vacía: " + vacia.sumarDuracionTotalRecursivo() + " (esperado: 0)");

		// ---- EJERCICIO 7: Recursividad suma condicional ----
		System.out.println("\n=== EJERCICIO 7: Recursividad suma favoritas ===");
		// Favoritas en pl: C01(50), C03(10), C04(40), C05(80) -> suma = 180 (excluye C02: 20)
		System.out.println("Suma plays favoritas: " + pl.sumarReproduccionesFavoritasRecursivo() + " (esperado: 180)");
		System.out.println("Suma plays sin favoritas: " + sinFav.sumarReproduccionesFavoritasRecursivo() + " (esperado: 0)");

		// ---- EJERCICIO 8: Mayor racha creciente (bucles anidados) ----
		System.out.println("\n=== EJERCICIO 8: Mayor racha plays creciente ===");
		// Reproducciones en pl: [50, 20, 10, 40, 80] -> racha [10, 40, 80] -> longitud 3
		System.out.println("Racha creciente plays en pl: " + pl.mayorRachaReproduccionesCreciente() + " (esperado: 3)");
		System.out.println("Racha en vacía: " + vacia.mayorRachaReproduccionesCreciente() + " (esperado: 0)");
		System.out.println("Racha en 1 canción: " + sinFav.mayorRachaReproduccionesCreciente() + " (esperado: 1)");

		// ---- EJERCICIO 9: Mayor racha favoritas y duración no decreciente ----
		System.out.println("\n=== EJERCICIO 9: Mayor racha favoritas sin bajar duración ===");
		Playlist r9 = new Playlist("Racha Compleja");
		// (fav, dur): (T,100), (T,100), (T,150), (F,200), (T,120), (T,180), (T,170)
		// Rachas válidas: [0,1,2] -> long. 3; [4,5] -> long. 2; [6] -> long. 1 -> Máxima = 3
		r9.agregarCancion(new Cancion("K1", "A", "X", 100, 1, true));
		r9.agregarCancion(new Cancion("K2", "B", "X", 100, 2, true));
		r9.agregarCancion(new Cancion("K3", "C", "X", 150, 3, true));
		r9.agregarCancion(new Cancion("K4", "D", "X", 200, 4, false));
		r9.agregarCancion(new Cancion("K5", "E", "X", 120, 5, true));
		r9.agregarCancion(new Cancion("K6", "F", "X", 180, 6, true));
		r9.agregarCancion(new Cancion("K7", "G", "X", 170, 7, true));
		System.out.println("Racha compleja r9: " + r9.mayorRachaFavoritasSinBajarDuracion() + " (esperado: 3)");
		System.out.println("Racha compleja sin favoritas: " + sinFav.mayorRachaFavoritasSinBajarDuracion() + " (esperado: 0)");

		// ---- EJERCICIO 10 (ENGLISH): firstLocalMinimumByPlays() ----
		System.out.println("\n=== EJERCICIO 10 (EN): firstLocalMinimumByPlays ===");
		// Plays en pl: [50, 20, 10, 40, 80] -> 10 < 20 y 10 < 40 -> Noche (C03)
		System.out.println("Local minimum en pl: " + pl.firstLocalMinimumByPlays().getTitulo() + " (esperado: Noche)");
		// Plays en r9: [1, 2, 3, 4, 5, 6, 7] -> estrictamente creciente -> null
		System.out.println("Local minimum en r9: " + r9.firstLocalMinimumByPlays() + " (esperado: null)");
		System.out.println("Local minimum con 1 canción: " + sinFav.firstLocalMinimumByPlays() + " (esperado: null)");
	}
}
