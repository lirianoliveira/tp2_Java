package tp2;
import java.util.Scanner;

public class Exercicio_12 {
	
	public static void main (String [] args) {
		
		Scanner leitura = new Scanner(System.in);
		
		String frase;
		
		
		System.out.print("Informe uma frase: ");
		frase = leitura.nextLine();
		
		String[] palavras = frase.split(" ");
		int contadorPalavras = palavras.length;
		
		System.out.print("O número de palavras na sua frase é: " +contadorPalavras);
		
		
	}

}
