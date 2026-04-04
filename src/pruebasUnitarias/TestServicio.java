package pruebasUnitarias;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import modelo.Ganadora;
import modelo.Vendedora;
import servicio.Premiacion;
import servicio.Reportes;

class TestServicio {

	@Test
	public void maximoDeUnaVendedoraTest() {

		Premiacion premio = new Premiacion();
		Vendedora[] vendedoras = new Vendedora[1];

		Vendedora vendedora1 = new Vendedora();
		vendedora1.cargarVenta(300);
		vendedora1.cargarVenta(400);
		vendedora1.cargarVenta(500);
		vendedoras[0] = vendedora1;

		assertEquals(900, premio.maximoDeUnaVendedora(vendedora1, 2));

	}

	@Test
	public void maximoEntreTodasLasVendedorasTest() {
		Premiacion premio = new Premiacion();
		Vendedora[] vendedoras = new Vendedora[3];
		Ganadora ganadora = new Ganadora();

		Vendedora vendedora1 = new Vendedora();
		Vendedora vendedora2 = new Vendedora();
		Vendedora vendedora3 = new Vendedora();
		
		vendedora1.cargarVenta(10);
		vendedora1.cargarVenta(400);
		vendedora1.cargarVenta(500);
		
		vendedora2.cargarVenta(1);
		vendedora2.cargarVenta(400);
		vendedora2.cargarVenta(500);
		
		vendedora3.cargarVenta(100);
		vendedora3.cargarVenta(400);
		vendedora3.cargarVenta(500);
		
		vendedoras[0] = vendedora1;
		vendedoras[1] = vendedora2;
		vendedoras[2] = vendedora3;
		
		ganadora = premio.maximoDeTodasLasVendedoras(vendedoras, 3);
		assertEquals(1000, ganadora.getSumatoriaDeVentasConsecutivas());
		
	}
	
	@Test
	public void testGenerarReporteDeVendedoraYVentas() {
		Reportes reporte = new Reportes();
		Vendedora[] vendedoras = new Vendedora[3];
		String contenidoDelArchivo = "";
		String contenidoEsperado = " ";

		Vendedora vendedora1 = new Vendedora();
		Vendedora vendedora2 = new Vendedora();
		Vendedora vendedora3 = new Vendedora();
		
		vendedora1.cargarVenta(100);
		vendedora1.cargarVenta(400);
		vendedora1.cargarVenta(500);
		
		vendedora2.cargarVenta(100);
		vendedora2.cargarVenta(400);
		vendedora2.cargarVenta(500);
		
		vendedora3.cargarVenta(100);
		vendedora3.cargarVenta(400);
		vendedora3.cargarVenta(500);
		
		vendedoras[0] = vendedora1;
		vendedoras[1] = vendedora2;
		vendedoras[2] = vendedora3;
		
		contenidoEsperado = "3\n"
				+ "3\n"
				+ "100\n"
				+ "400\n"
				+ "500\n"
				+ "3\n"
				+ "100\n"
				+ "400\n"
				+ "500\n"
				+ "3\n"
				+ "100\n"
				+ "400\n"
				+ "500\n"
				+ "3";
		
		contenidoDelArchivo = reporte.generarReporteDeVendedorasYVentas(vendedoras, 3);
		assertEquals(contenidoEsperado, contenidoDelArchivo);
		
	}
	
	@Test
	public void testgGenerarReporteDeResultados() {
		Premiacion premio = new Premiacion();
		Reportes reporte = new Reportes();
		Vendedora[] vendedoras = new Vendedora[3];
		String contenido = " ";

		Vendedora vendedora1 = new Vendedora();
		Vendedora vendedora2 = new Vendedora();
		Vendedora vendedora3 = new Vendedora();
		
		vendedora1.cargarVenta(10);
		vendedora1.cargarVenta(400);
		vendedora1.cargarVenta(500);
		
		vendedora2.cargarVenta(1);
		vendedora2.cargarVenta(400);
		vendedora2.cargarVenta(500);
		
		vendedora3.cargarVenta(100);
		vendedora3.cargarVenta(400);
		vendedora3.cargarVenta(500);
		
		vendedoras[0] = vendedora1;
		vendedoras[1] = vendedora2;
		vendedoras[2] = vendedora3;
		
		Ganadora ganadora = new Ganadora();
		
		ganadora = premio.maximoDeTodasLasVendedoras(vendedoras, 100);
		
		contenido = reporte.generarReporteDeResultados(ganadora);
		System.out.println(contenido);
		
		
	}

}
