package servicio;

import modelo.Ganadora;
import modelo.Vendedora;

public class Reportes {
	
	public String generarReporteDeVendedorasYVentas(Vendedora[] vendedoras, int nVentasConsecutivas) {

		StringBuilder sb = new StringBuilder();

		sb.append(vendedoras.length + "\n");
		for (int i = 0; i < vendedoras.length; i++) {
			sb.append(vendedoras[i].getCantidadDeVentas() + "\n");
			for (int j = 0; j < vendedoras[i].getCantidadDeVentas(); j++) {
				sb.append(vendedoras[i].getVentas()[j] + "\n");
			}
		}
		sb.append(nVentasConsecutivas);

		return sb.toString();
	}

	public String generarReporteDeResultados(Ganadora ganadora) {

		StringBuilder sb = new StringBuilder();
		
		if(ganadora.isexisteGanadora() == false) {//si no hubo ganadora
			
			if(ganadora.isBanderaNVentasExiste()== false) {//porque no hubo nventas
				sb.append("No hay ganadoras");
			}else if(ganadora.isBanderaNVentasExiste()== true) {
				sb.append("No se puede desempatar");//o no se pudo desempatar
			}
			
		}else {
			sb.append(ganadora.getNumeroDeVendedora() + "\n");
			sb.append(ganadora.getnVentasConsecutivas() + " " + ganadora.getSumatoriaDeVentasConsecutivas());
		}
		return sb.toString();
	}
	
}
