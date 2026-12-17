package test;

import tipos.Envio;
import tipos.GestorEnvios;

/**
 * Banco de pruebas completo para KitExamenUD3_Extras:
 * - Prueba Envio (constructores, derivados, equals/hashCode/toString).
 * - Prueba las 5 actividades inéditas + eliminación simple y múltiple hacia atrás.
 */
public class TestKitExamen {

	public static void main(String[] args) {
		// =====================================================================
		// 0. PRUEBAS CLASE Envio Y equals(Object obj)
		// =====================================================================
		System.out.println("=== 0. Clase Envio y equals ===");
		Envio e1 = new Envio("E01", "Sevilla", 2.0, 10.0, false, false);
		Envio e1Clon = new Envio("E01", "Madrid", 99.0, 500.0, true, true);
		Envio e2 = new Envio("E02", "Córdoba", 5.0, 50.0);

		System.out.println("e1 == e1Clon: " + (e1 == e1Clon) + " (esperado: false)");
		System.out.println("e1.equals(e1Clon): " + e1.equals(e1Clon) + " (esperado: true)");
		System.out.println("e1.equals(null): " + e1.equals(null) + " (esperado: false)");
		System.out.println("e1.equals(\"E01\"): " + e1.equals("E01") + " (esperado: false)");
		System.out.println("e1.hashCode() == e1Clon.hashCode(): "
				+ (e1.hashCode() == e1Clon.hashCode()) + " (esperado: true)");
		System.out.println("e2 con IVA: " + e2.getCosteConIva() + " (esperado: 60.5)");
		System.out.println("e2 en gramos: " + e2.getPesoGramos() + " (esperado: 5000.0)");

		GestorEnvios vacio = new GestorEnvios("Vacío");

		// =====================================================================
		// 1. ACTIVIDAD INÉDITA 1: estaOrdenadoPorPesoAscendente()
		// =====================================================================
		System.out.println("\n=== 1. Ordenado por peso ascendente ===");
		GestorEnvios gOrdenado = new GestorEnvios("Ordenado");
		gOrdenado.agregarEnvio(new Envio("O1", "Sevilla", 1.5, 10.0));
		gOrdenado.agregarEnvio(new Envio("O2", "Huelva", 3.0, 20.0));
		gOrdenado.agregarEnvio(new Envio("O3", "Cádiz", 4.2, 15.0));
		System.out.println("Vacío: " + vacio.estaOrdenadoPorPesoAscendente() + " (esperado: true)");
		System.out.println("Ordenado [1.5, 3.0, 4.2]: "
				+ gOrdenado.estaOrdenadoPorPesoAscendente() + " (esperado: true)");

		gOrdenado.agregarEnvio(new Envio("O4", "Málaga", 4.2, 30.0)); // empate rompe orden estricto
		System.out.println("Con empate [1.5, 3.0, 4.2, 4.2]: "
				+ gOrdenado.estaOrdenadoPorPesoAscendente() + " (esperado: false)");

		// =====================================================================
		// 2. ACTIVIDAD INÉDITA 2: obtenerMayorCosteRecursivo()
		// =====================================================================
		System.out.println("\n=== 2. Máximo recursivo ===");
		GestorEnvios gDatos = new GestorEnvios("Principal");
		gDatos.agregarEnvio(new Envio("P1", "Sevilla", 2.0, 10.0));
		gDatos.agregarEnvio(new Envio("P2", "Granada", 4.0, 50.0));
		gDatos.agregarEnvio(new Envio("P3", "Jaén", 4.0, 20.0));
		gDatos.agregarEnvio(new Envio("P4", "Almería", 4.0, 40.0));
		gDatos.agregarEnvio(new Envio("P5", "  granada ", 1.0, 15.0));
		System.out.println("Máximo en vacío: " + vacio.obtenerMayorCosteRecursivo() + " (esperado: 0.0)");
		System.out.println("Máximo en gDatos [10, 50, 20, 40, 15]: "
				+ gDatos.obtenerMayorCosteRecursivo() + " (esperado: 50.0)");
		GestorEnvios uno = new GestorEnvios("Uno");
		uno.agregarEnvio(new Envio("U1", "Málaga", 1.0, 22.5));
		System.out.println("Máximo con 1 envío: " + uno.obtenerMayorCosteRecursivo() + " (esperado: 22.5)");

		// =====================================================================
		// 3. ACTIVIDAD INÉDITA 3: hayDestinosRepetidos()
		// =====================================================================
		System.out.println("\n=== 3. Detectar destinos repetidos ===");
		// En gDatos: "Granada" y "  granada " -> true
		System.out.println("Repetidos en gDatos: " + gDatos.hayDestinosRepetidos() + " (esperado: true)");
		System.out.println("Repetidos en gOrdenado: " + gOrdenado.hayDestinosRepetidos() + " (esperado: false)");
		System.out.println("Repetidos en vacío: " + vacio.hayDestinosRepetidos() + " (esperado: false)");

		// =====================================================================
		// 4. ACTIVIDAD INÉDITA 4: mayorSumaCosteEnVentana(k)
		// =====================================================================
		System.out.println("\n=== 4. Mayor suma en ventana fija k ===");
		// Costes gDatos: [10, 50, 20, 40, 15], k=3 -> 80, 110, 75 -> 110.0
		System.out.println("Ventana k=3 en gDatos: " + gDatos.mayorSumaCosteEnVentana(3) + " (esperado: 110.0)");
		System.out.println("Ventana k=2 en gDatos: " + gDatos.mayorSumaCosteEnVentana(2) + " (esperado: 70.0)");
		System.out.println("Ventana k=0 (inválida): " + gDatos.mayorSumaCosteEnVentana(0) + " (esperado: 0.0)");
		System.out.println("Ventana k=9 (mayor que size): " + gDatos.mayorSumaCosteEnVentana(9) + " (esperado: 0.0)");

		// =====================================================================
		// 5. ACTIVIDAD INÉDITA 5 (ENGLISH): hasPlateau()
		// =====================================================================
		System.out.println("\n=== 5. (EN) hasPlateau ===");
		// Pesos gDatos: [2.0, 4.0, 4.0, 4.0, 1.0] -> tres 4.0 seguidos -> true
		System.out.println("Meseta en gDatos: " + gDatos.hasPlateau() + " (esperado: true)");
		System.out.println("Meseta en gOrdenado: " + gOrdenado.hasPlateau() + " (esperado: false)");
		System.out.println("Meseta en 1 envío: " + uno.hasPlateau() + " (esperado: false)");

		// =====================================================================
		// 6. ACTIVIDAD 6: Eliminar de un ArrayList (1 elemento y VARIOS hacia atrás)
		// =====================================================================
		System.out.println("\n=== 6. Eliminar de ArrayList ===");
		GestorEnvios gBorrar = new GestorEnvios("Borrado");
		// Colocamos entregados CONSECUTIVOS al inicio, en medio y al final
		// para comprobar que el recorrido hacia atrás no se salta ninguno.
		gBorrar.agregarEnvio(new Envio("B1", "Sevilla", 1.0, 5.0, false, true));  // borrar
		gBorrar.agregarEnvio(new Envio("B2", "Cádiz", 1.0, 6.0, false, true));    // borrar (consecutivo!)
		gBorrar.agregarEnvio(new Envio("B3", "Huelva", 2.0, 7.0, false, false));  // queda
		gBorrar.agregarEnvio(new Envio("B4", "Córdoba", 3.0, 8.0, false, true));  // borrar
		gBorrar.agregarEnvio(new Envio("B5", "Jaén", 4.0, 9.0, false, false));    // queda
		gBorrar.agregarEnvio(new Envio("B6", "Málaga", 5.0, 10.0, false, true));  // borrar
		gBorrar.agregarEnvio(new Envio("B7", "Almería", 6.0, 11.0, false, true)); // borrar (consecutivo!)

		System.out.println("Eliminar B3? No, probamos B99 (inexistente): "
				+ gBorrar.eliminarEnvioPorCodigo("B99") + " (esperado: false)");
		System.out.println("Antes de eliminarEntregados: " + gBorrar.contarEnvios() + " (esperado: 7)");
		Integer numBorrados = gBorrar.eliminarEntregados();
		System.out.println("Entregados eliminados: " + numBorrados + " (esperado: 5)");
		System.out.println("Envíos restantes: " + gBorrar.contarEnvios() + " (esperado: 2 -> B3 y B5)");
		for (Envio e : gBorrar.getEnvios()) {
			System.out.println("  Queda: " + e.getCodigo() + " (" + e.getDestino() + ")");
		}
		System.out.println("Eliminar único B3 (for + break): "
				+ gBorrar.eliminarEnvioPorCodigo("B3") + " (esperado: true)");
		System.out.println("Eliminar B3 otra vez: "
				+ gBorrar.eliminarEnvioPorCodigo("B3") + " (esperado: false)");
		System.out.println("Restante final: " + gBorrar.contarEnvios() + " (esperado: 1 -> B5)");
	}
}
