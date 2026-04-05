package modelo;

public class Vendedora {
	
	private int cantidadDeVentas;
	private int[] ventas;
	private int numeroDeVendedora;
	private int indice = 0;


	public Vendedora() {
	}
	
	public int getNumeroDeVendedora() {
		return numeroDeVendedora;
	}

	public void setNumeroDeVendedora(int numeroDeVendedora) {
		this.numeroDeVendedora = numeroDeVendedora;
	}

	public int getCantidadDeVentas() {
		return cantidadDeVentas;
	}
	
	public void setCantidadDeVentas(int cantidadDeVentas) {
		this.cantidadDeVentas = cantidadDeVentas;
		this.ventas = new int[this.cantidadDeVentas];//el arreglo no tiene más tamaño 0
	}

	public int[] getVentas() {
		return this.ventas;
	}

	public void cargarVenta(int importe){
		
		if(indice < cantidadDeVentas) {
			ventas[indice] = importe;
			indice++;
		}
	}
	
}
