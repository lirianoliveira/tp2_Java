package tp2;
import java.util.Scanner;
public class Exercicio_11 {

	public static void main (String [] args) {
		Scanner leitura = new Scanner(System.in);
		
		int numeroInicial;
		int incremento;
		
		
		System.out.print("Informe o número para iniciar");
		numeroInicial = leitura.nextInt();
		
		System.out.print("Informe o incremento: ");
		incremento = leitura.nextInt();
		
		
		for(int i = numeroInicial; i<=100; i+= incremento) {
			System.out.print(i + ", ");
			
			}
			
			int proximo = numeroInicial;
			while(proximo <=100) {
				proximo += incremento;
			}
			System.out.print(proximo + ". ");
			
			
	
				

		}
		
		
	} 
