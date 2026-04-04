package modelo;

public class Vendedora {
	
	private int indice;
	private int[] ventas;
	private int numeroDeVendedora;


	public Vendedora() {
		this.ventas = new int[100];
	}
	
	public int getNumeroDeVendedora() {
		return numeroDeVendedora;
	}

	public void setNumeroDeVendedora(int numeroDeVendedora) {
		this.numeroDeVendedora = numeroDeVendedora;
	}

	public int getCantidadDeVentas() {
		return indice;
	}

	public int[] getVentas() {
		return this.ventas;
	}
	
	public void cargarVenta(int importe){
		
		if(indice < ventas.length) {
			ventas[indice] = importe;
			indice++;
		}
	}
	
	public int asignarNumeroDeVendedora(int i){
		
		this.numeroDeVendedora = i;
		
		return this.getNumeroDeVendedora();
	}

}
