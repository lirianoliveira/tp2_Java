package tp2;

import java.util.Scanner;

public class Excercicio_3 {
	
	public static void main (String[] args) {
		
		Scanner leitura = new Scanner(System.in);
		
		
		double valor;
		int escolhaMoeda;
		
		double dolar = 5.32;
		double euro = 6.15;
		double libra = 7.01;
		double conversao;

		
		System.out.print("Informa o valor em Real: ");
		valor = leitura.nextDouble();
		
		System.out.print("1: Dólar \n2: Euro \n3: Libra  \nInforma para qual moeda deseja a conversão:");
		escolhaMoeda = leitura.nextInt();
		
		if (escolhaMoeda == 1) {
			
			conversao = valor /dolar;	
			System.out.print("O valor convertido para dólar é: " + conversao);
			
		} else if (escolhaMoeda == 2) {
			conversao = valor / euro;
			System.out.print("O valor convertido para euro é: " + conversao);
		} else if (escolhaMoeda == 3) {
			conversao = valor /libra;
			System.out.print("O valor convertido para libra é: " + conversao);
			
		}
		
		leitura.close();
		
	}

}
