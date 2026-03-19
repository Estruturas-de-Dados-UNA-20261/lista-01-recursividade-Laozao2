import java.util.Scanner;

public class Desafio {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		int n;
		
		System.out.println("Digite o número de discos: ");
		n = Integer.parseInt(scanner.nextLine());
		
		resolverTorreHanoi(n, 'A', 'C', 'B');

	}
	
	public static void resolverTorreHanoi(int n, char origem, char destino, char auxiliar) {
		
		if(n == 1) {
			System.out.println("Mover disco " + n + " de " + origem + " para " + destino);
			return;
		}
		
		resolverTorreHanoi(n-1, origem, auxiliar, destino);
		
		System.out.println("Mover disco " + n + " de " + origem + " para " + destino);
		
		resolverTorreHanoi(n-1, auxiliar, destino, origem);
	}

}