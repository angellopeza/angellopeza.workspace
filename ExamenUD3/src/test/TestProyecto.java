package test;

import tipos.CajaRegalos;
import tipos.Trineo;

public class TestProyecto {
	public static void main(String[] args) {
		Trineo t1 = new Trineo ("Trineo 1");
		CajaRegalos C01 = new CajaRegalos("C01", "Sevilla", 10,4);
		CajaRegalos C02 = new CajaRegalos("C02", "Madrid", 8,6);
		CajaRegalos C03 = new CajaRegalos("C03", "Sevilla", 6,3);
		CajaRegalos C04 = new CajaRegalos("C04", "Sevilla", 6,0);
		System.out.println("=== PRIMERA COMPROBACION ===");
		System.out.println(t1.agregarCaja(C01));
		System.out.println(t1.agregarCaja(C02));		
		System.out.println(t1.agregarCaja(C03));
		System.out.println(t1.agregarCaja(C04));
	
		System.out.println("=== SEGUNDA COMPROBACION ===");
		System.out.println(t1.agregarCaja(C01));
		System.out.println(t1.necesitaRevision("C04"));
		System.out.println(t1.obtenerCajasDisponibles("C01", 2));
		System.out.println(t1.menosHuecosLibres());
		
		System.out.println("=== TERCERA COMPROBACION ===");
		System.out.println(t1.contarDescensos(3));
		System.out.println(t1.sumarHuecosLibresRecursivo());
	}
}
