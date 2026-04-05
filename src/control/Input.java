package control;

import java.util.InputMismatchException;
import java.util.Scanner;

import javax.swing.JOptionPane;

import modelo.Ganadora;
import modelo.Vendedora;
import repositorio.Archivo;
import servicio.Premiacion;
import servicio.Reportes;

public class Input {
	public static void main(String[] args) {

		System.out.println("PREMIACIÓN DE VENDEDORAS - SUPERMERCADO NOCHE\n");
		Scanner scanner = new Scanner(System.in);
		Vendedora[] vendedoras;
		int nVentasConsecutivas = 0;

		while (true) {
			System.out.println("¿Cuántas vendedoras van a competir?\n");

			try {
				int cuantasVendedoras = scanner.nextInt();

				if (cuantasVendedoras > 100 || cuantasVendedoras < 1) {
					System.out.println("Cantidad inválida (de 1 a 100)\n");
				} else {
					vendedoras = new Vendedora[cuantasVendedoras];// length del arreglo de vendedoras
					break;
				}
			} catch (InputMismatchException e) {
				System.out.println("No es un número. Intentá de nuevo\n");
				scanner.next();
			}
		}

		for (int i = 0; i < vendedoras.length; i++) {

			while (true) {

				System.out.println("Vendedora n° " + (i + 1) + ": ingresá cantidad de ventas");

				try {
					int cantVentas = scanner.nextInt();

					if (cantVentas > 1000 || cantVentas < 1) {
						System.out.println("Cantidad inválida (de 1 a 1000)\n");
					} else {
						Vendedora vendedora = new Vendedora();
						vendedoras[i] = vendedora;
						vendedoras[i].setCantidadDeVentas(cantVentas);
						vendedoras[i].setNumeroDeVendedora(i + 1);

						for (int j = 0; j < cantVentas; j++) {
							System.out.println("Vendedora n° " + vendedoras[i].getNumeroDeVendedora()
									+ ": ingresá el monto de la venta n° " + (j + 1));
							try {
								int monto = scanner.nextInt();

								if (monto > 5000 || monto < 1) {
									System.out.println("Monto inválido (de 1 a 5000)\n");
								} else {
									vendedoras[i].cargarVenta(monto);
								}

							} catch (InputMismatchException e) {
								System.out.println("No es un número. Intentá de nuevo\n");
								scanner.next();
							}
						}
						break;
					}
				} catch (InputMismatchException e) {
					System.out.println("No es un número. Intentá de nuevo\n");
					scanner.next();
				}
			}
		}
		while(true) {
			System.out.println("Ingresá cantidad de ventas consecutivas a considerar\n");
			try {
				nVentasConsecutivas = scanner.nextInt();
				
				if(nVentasConsecutivas < 1 || nVentasConsecutivas > 1000) {
					System.out.println("Cantidad inválida (de 1 a 1000)\n");
				}else {
					break;
				}
			}catch (InputMismatchException e) {
				System.out.println("No es un número. Intentá de nuevo\n");
				scanner.next();
			}
		}
		
		System.out.println("Generando el archivo para la premiación:\n");
		
		
		String tYc = " ";
		String contenido = " ";
		String respuesta =" ";
		System.out.println("Querés ver el formato del archivo?");
		
		while(true) {
			respuesta= scanner.nextLine();

			if(respuesta.toLowerCase().equals("si") || respuesta.toLowerCase().equals("no")) {
				if(respuesta.toLowerCase().equals("si")) {
					System.out.println(" • Primera línea: cantidad C ( 1 ≤ C ≤ 100 ) de vendedoras. \n• Segunda línea: cantidad V1 de ventas realizadas por la primera vendedora. \n• V1 líneas con el importe de cada una de las ventas. \n• Una línea con la cantidad V2 de ventas de la segunda vendedora. \n• V2 líneas con el importe de cada una de las ventas. \nY así sucesivamente hasta la última vendedora.  \nLa cantidad de ventas de cada vendedora satisface:  1 ≤ Vi ≤ 1.000; \ny el importe  de cada venta satisface: 0 < m ≤ 5.000. \n• Último renglón: N, la cantidad de ventas consecutivas a tener en cuenta para iniciar la búsqueda de la ganadora ( 1 ≤ N ≤ 1.000 ). \n3 \n3 \n20 \n44 \n10 \n4 \n5 \n7 \n46 \n18 \n5 \n10 \n24 \n40 \n10 \n5 \n2 \n");
					break;
				}else {
					break;
				}
			}else {
				System.out.println("Ingresá 'si' o 'no'");
			}
		}
		
		Reportes reporte = new Reportes();
		Archivo archivo = new Archivo();
		
		contenido = reporte.generarReporteDeVendedorasYVentas(vendedoras, nVentasConsecutivas);
		
		archivo.crearArchivo("premio.in", contenido);
		
		System.out.println("-----Comienza la premiación-----\n");

		Premiacion premio = new Premiacion();
		Ganadora ganadora = new Ganadora();
		
		ganadora = premio.maximoDeTodasLasVendedoras(vendedoras, nVentasConsecutivas);
		
		System.out.println("-----La premiación finalizó correctamente-----\n\n");
		System.out.println("-----Elaborando reporte de resultados-----\n\n");
		
		contenido = reporte.generarReporteDeResultados(ganadora);
		
		archivo.crearArchivo("premio.out", contenido);
		System.out.println("La pemiación finalizó. ¡Resultados disponibles!\n");
	}
}
