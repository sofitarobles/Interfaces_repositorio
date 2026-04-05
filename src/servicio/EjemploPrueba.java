package servicio;

import modelo.Ganadora;
import modelo.Vendedora;
import repositorio.Archivo;

public class EjemploPrueba {
	public static void main(String[] args) {
		
		Vendedora[] vendedoras = new Vendedora[3];
		Premiacion premio = new Premiacion();
		Ganadora ganadora = new Ganadora();
		Reportes reporte = new Reportes();
		
		Archivo archivo = new Archivo();
		String contenido;
		String resultados;

		Vendedora vendedora1 = new Vendedora();
		Vendedora vendedora2 = new Vendedora();
		Vendedora vendedora3 = new Vendedora();
		
		vendedora1.cargarVenta(2);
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
		
		contenido = reporte.generarReporteDeVendedorasYVentas(vendedoras, 3);
		
		ganadora = premio.maximoDeTodasLasVendedoras(vendedoras, 3);
		
		resultados =reporte.generarReporteDeResultados(ganadora);
		
		archivo.crearArchivo("C:\\Users\\sofia\\Desktop\\premio.in", contenido);
		archivo.crearArchivo("C:\\Users\\sofia\\Desktop\\resultados.out", resultados);
	
	}
}
