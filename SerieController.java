//recursiva que rebedo um numero  natural n retorne o resultado da serie 

package controller;

public class SerieController {
	
	public SerieController() {
		super();
	}
	
	public double calcularSerie(int n) {
		//CONDICAO DE PARADA, SE N FOR IGUAL A 1
		if (n == 1) {
			return 1.0;
		} else {
			return (1.0 / fatorial(n)) + calcularSerie (n-1);
		}
	}
	
	private int fatorial (int n) {
		if (n <= 1){
			return 1;
		}
		return n * fatorial (n - 1);
	}
}