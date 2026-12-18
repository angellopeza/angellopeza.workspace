package tipos;

import java.util.ArrayList;
import java.util.List;

public class Trineo {
	
	// ATRIBUTOS
	private String nombre;
	private List<CajaRegalos> cajas;
	
	// CONSTRUCTORES
	public Trineo(String nombre) {
		this.nombre = nombre;
		this.cajas = new ArrayList<>();
	}

	// GETTERS & SETTERS
	public String getNombre() {
		return nombre;
	}

	public List<CajaRegalos> getCajas() {
		return new ArrayList<>(cajas);
	}
	
	// METODOS
	public CajaRegalos buscarCaja(String codigo, Integer minimo) {
		CajaRegalos res=null;
			if(codigo != null) {
				for (CajaRegalos regalo : cajas) {
					if (regalo.getCodigo().equals(codigo) && regalo.getRegalos()>=minimo) {
					res=regalo;
					break;
					}
				}
			}
			return res;
	}
	
	public Boolean agregarCaja(CajaRegalos caja) {
		Boolean res=false;
		if (cajas!=null && buscarCaja(caja.getCodigo(), 0)==null && (caja.getDestino().equals("Sevilla") || caja.getDestino().equals("Madrid"))) {
			cajas.add(caja);
			res=true;
		}
		return res;
	}
	
	public Boolean necesitaRevision(String codigo) { // FALTA POR HACER /////////////////////////////////////////////////
		Boolean res=false;
			
		return res;
	}
	
	public CajaRegalos firstBalancedBox() {
		CajaRegalos res = null;
	    for (int i = 1; i < cajas.size() - 1; i++) {
	        int current = cajas.get(i).getRegalos();
	        int previous = cajas.get(i - 1).getRegalos();
	        int next = cajas.get(i + 1).getRegalos();
		        if (previous != next && current==previous+next/2) {
		            res = cajas.get(i);
		            break;
		        }
	    }
	    return res;
	}
	
	public Integer contarDescensos(Integer diferencia) {
		Integer res = 0;
		for (int i = 0; i < cajas.size(); i++) {
			for (int j = i+1; j < cajas.size(); j++) {
				CajaRegalos unRegalo = cajas.get(i);
				CajaRegalos otroRegalo = cajas.get(j);
				if (unRegalo.getRegalos()-otroRegalo.getRegalos()>=diferencia) {
					res++;
				}
			}
			
		}
		return res;
	
		// Evitamos comparar una caja consigo misma ya que en el bucle anidado le indicamos que tiene que coger la siguiente de donde este la i ahora mismo para hacer lo que nos pida.
		// Evitamos repetir contar la misma pareja dos veces ya que con los bucles anidados recorremos todas las posibles opciones de un numero y luego pasamos al siguiente sin volver a comparar con los anteriores.
	}	
	public Integer sumarHuecosLibresRecursivo() {
		return sumarHuecosLibresRecursivo(0);
	}
	
	private Integer sumarHuecosLibresRecursivo(Integer i) {
	    int contador = 0;
	    if (i == cajas.size()) { // Caso base para que pare la recursividad en cuanto llegue al tamaño de la lista.
	        contador = 0;
	    } else { // caso recursivo, mientras la i sea menor que la lista entrara y sumara 1 al contador y pasara a la siguiente i si cumple las condiciones y sino solo pasa a la asiguiente i.
	        if (cajas.get(i).getCapacidad()-cajas.get(i).getRegalos()>0) {
	        	Integer hueco = cajas.get(i).getCapacidad()-cajas.get(i).getRegalos();
	            contador = hueco + sumarHuecosLibresRecursivo(i + 1);
	        } else {
	            contador = sumarHuecosLibresRecursivo(i + 1);
	        }
	    }
	    return contador;
	}

	public CajaRegalos menosHuecosLibres() {
		CajaRegalos res = null;
		for (CajaRegalos cr : cajas) {
			if (res == null || cr.getRegalos() > res.getRegalos()) {
				res = cr;
			}
		}
		return res;
	}
	
	public List<CajaRegalos> obtenerCajasDisponibles(String codigo, Integer minimo){
		List<CajaRegalos> res = new ArrayList<>();
		
		return res;
	}
	
	}
