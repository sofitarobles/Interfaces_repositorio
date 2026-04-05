package repositorio;

import java.io.*;

public class Archivo {

	public Archivo() {
	}

	public void crearArchivo(String nombre, String contenido) {

		File archivo = new File(nombre);
		try {
			BufferedWriter bw = new BufferedWriter(new FileWriter(archivo));
			bw.append(contenido);
			bw.close();
			System.out.println("Archivo creado correctamente");
		} catch (IOException e) {
			System.out.println("No se pudo crear el archivo");
			e.printStackTrace();
		}
	}

	public String leerArchivo(String nombre) {

		String linea;
		StringBuilder sb = new StringBuilder();
		File archivo = new File(nombre);
		try {
			BufferedReader br = new BufferedReader(new FileReader(archivo));
			while ((linea = br.readLine()) != null) {
				sb.append(linea).append("\n");
			}
		} catch (IOException e) {// 2 excepciones: no se encuentra archivo
			e.printStackTrace(); // y no se pudo leer la linea
		}
		return sb.toString();
	}

}
