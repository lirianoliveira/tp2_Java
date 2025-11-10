package tp2;


import java.util.Scanner;
import java.time.Year;

public class Excercicio_6 {

	public static void main (String [] args) {
		
		
		Scanner leitura = new Scanner(System.in);
		
		int ano;
		
		
		System.out.print("Informe um ano, no seguinte formato yyyy: ");
		ano = leitura.nextInt();
		

		
		if(Year.isLeap(ano)) {
			
		System.out.print("O ano de " +ano+" é um ano bissexto");
		} else 
		{
			System.out.print("O ano de " +ano+" não é um ano bissexto");
		}
	
		

		leitura.close();
		
		
	
		
	}
}
