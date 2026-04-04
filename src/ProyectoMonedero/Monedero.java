package ProyectoMonedero;

public class Monedero {
	
	private double dinero;
	

	public Monedero(double dineroInicial) {
		this.dinero = dineroInicial;
	}
	
	public void ingresarDinero(double dineroAIngresar){
		this.dinero += dineroAIngresar;
	}
	
	public double sacarDinero(double dineroASacar) throws SaldoInsuficienteException{
		
		if (this.dinero <= dineroASacar) {
			throw new SaldoInsuficienteException("Saldo Insuficiente");
		}
		
		this.dinero -= dineroASacar;
		
		return dineroASacar;
	}
	
	public double verCuantoDineroQueda(){
		return this.dinero;
	}

}
