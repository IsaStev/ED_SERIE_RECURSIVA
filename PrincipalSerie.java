package view;
import controller.SerieController;
public class PrincipalSerie {
	
	public static void main (String [] args) {
		
		SerieController sc = new SerieController();
		
		int n = 3;
		double resultado = sc.calcularSerie(n);
		
		System.out.println("O resultado da série para n = " + n + " é: " + resultado);
	}
}