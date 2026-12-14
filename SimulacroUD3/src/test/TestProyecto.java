package test;

import tipos.Videojuego;

public class TestProyecto {

	public static void main(String[] args) {
		
		/* EJERCICIO 01 */
		
		Videojuego V01 = new Videojuego("1", "Minecraft", 90, false);
		System.out.println(V01);
		
		V01.jugar(30);
		System.out.println(V01);
		
		V01.jugar(-20);
		
		V01.completar();
		System.out.println(V01);
		
		V01.jugar(20);
		System.out.println(V01);	
	}

}
