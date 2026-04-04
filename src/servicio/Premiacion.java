package servicio;

import modelo.Ganadora;
import modelo.Vendedora;

public class Premiacion {

	public Premiacion() {
	}

	public int maximoDeUnaVendedora(Vendedora vendedora, int nVentasConsecutivas) {

		int suma = 0;
		int maximoDeLaVendedora = 0;

		for (int j = 0; j <= vendedora.getCantidadDeVentas() - nVentasConsecutivas; j++) {
			
			suma = 0;
			
			for (int k = 0; k < nVentasConsecutivas; k++) {

				suma += vendedora.getVentas()[j + k];//
			}
			if (suma > maximoDeLaVendedora) {
				maximoDeLaVendedora = suma;
			}
			
		}
		return maximoDeLaVendedora;

	}

	public Ganadora maximoDeTodasLasVendedoras(Vendedora[] vendedoras, int nVentasConsecutivas) {

		Ganadora ganadora = new Ganadora();
		int maximoDeUnaSolaVendedora = 0;
		int maximoDeTodasLasVendedoras = 0;
		int contadorDeGanadores = 0;
		int indiceGanador = -1;
		int sumatoriaDeVentasDeLaGanadora = 0;
		boolean banderaNVentasExisteONo = false;
		

		while (true) {

			maximoDeTodasLasVendedoras = 0;
			contadorDeGanadores = 0;
			indiceGanador = -1;

			for (int i = 0; i < vendedoras.length; i++) {

				if (vendedoras[i].getCantidadDeVentas() >= nVentasConsecutivas) {
					banderaNVentasExisteONo = true;

					maximoDeUnaSolaVendedora = this.maximoDeUnaVendedora(vendedoras[i], nVentasConsecutivas);

					if (maximoDeUnaSolaVendedora > maximoDeTodasLasVendedoras) {

						maximoDeTodasLasVendedoras = maximoDeUnaSolaVendedora;
						sumatoriaDeVentasDeLaGanadora = maximoDeUnaSolaVendedora;
						contadorDeGanadores = 1;
						indiceGanador = i;

					} else if (maximoDeUnaSolaVendedora == maximoDeTodasLasVendedoras) {

						contadorDeGanadores++;
					}
				}
			}

			if (contadorDeGanadores > 1) {
				nVentasConsecutivas++;

			} else if (contadorDeGanadores == 0) {//nventas fue valido alguna vez?
				ganadora.setBanderaNVentasExiste(banderaNVentasExisteONo);
				return ganadora;

			} else if (contadorDeGanadores == 1) {

				ganadora.setnVentasConsecutivas(nVentasConsecutivas);
				ganadora.setNumeroDeVendedora(indiceGanador+1);
				ganadora.setSumatoriaDeVentasConsecutivas(sumatoriaDeVentasDeLaGanadora);
				ganadora.setexisteGanadora(true);
				return ganadora;
			}
		}
		
	}

}
