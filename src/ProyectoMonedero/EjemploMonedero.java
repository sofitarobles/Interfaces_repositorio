package ProyectoMonedero;

public class EjemploMonedero {
	
	public static void main(String[] args) {
		try {
			Monedero miMonedero = new Monedero(500);
			
			miMonedero.sacarDinero(1000);
			
		} catch (SaldoInsuficienteException e) {
			System.out.println(e.getMessage());
		}
	}
}

