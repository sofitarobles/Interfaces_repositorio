package ProyectoMonedero;

public class SaldoInsuficienteException extends Exception {
	private static final long serialVersionUID = 1L;
	//no aprendí esto todavia, lo pongo para evitar el warning 

	public SaldoInsuficienteException(String mensaje) {
		super(mensaje);
	}
	
}
