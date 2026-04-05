package modelo;

public class Ganadora extends Vendedora{
	
	private int nVentasConsecutivas;
	private int sumatoriaDeVentasConsecutivas;
	boolean banderaNVentasExiste = false;
	boolean existeGanadora= false;

	public Ganadora() {

	}

	public int getnVentasConsecutivas() {
		return nVentasConsecutivas;
	}
	public void setnVentasConsecutivas(int nVentasConsecutivas) {
		this.nVentasConsecutivas = nVentasConsecutivas;
	}

	public int getSumatoriaDeVentasConsecutivas() {
		return sumatoriaDeVentasConsecutivas;
	}

	public void setSumatoriaDeVentasConsecutivas(int sumatoriaDeVentasConsecutivas) {
		this.sumatoriaDeVentasConsecutivas = sumatoriaDeVentasConsecutivas;
	}

	public boolean isBanderaNVentasExiste() {
		return banderaNVentasExiste;
	}

	public void setBanderaNVentasExiste(boolean banderaNVentasExisteONo) {
		this.banderaNVentasExiste = banderaNVentasExisteONo;
	}

	public boolean isexisteGanadora() {
		return existeGanadora;
	}

	public void setexisteGanadora(boolean huboEmpate) {
		this.existeGanadora = huboEmpate;
	}
	

}
