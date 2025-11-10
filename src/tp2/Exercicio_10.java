package tp2;
import java.util.Random;
import java.util.Scanner;
public class Exercicio_10 {

	public static void main (String [] args) {
		
		
		Scanner leitura = new Scanner(System.in);
		
		Random gerador = new Random();
		
		int numeAlea = gerador.nextInt(100)+1;
		int num;
		int tentativas = 0; 
		
		System.out.println(numeAlea);
		System.out.println("Tente adivinhar um número, entre 1 e 100.");
		System.out.print("Tente adivinhar o número: ");
		num = leitura.nextInt();
		
		while(num !=numeAlea) {
			System.out.print("\nNúmero errado, tente novamente adivinhar o número: ");
			num = leitura.nextInt();
			tentativas++;
			
			if(num < numeAlea) {
				System.out.print("\nInforme um número mais alto");
				
			} else if (num > numeAlea) {
				System.out.print("\nInforme um número mais baixo");
					
			} else {
				System.out.print("Parabéns, você acertou!");
				
			}
			
		}
		
		leitura.close();
	}
}