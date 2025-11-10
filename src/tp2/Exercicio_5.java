package tp2;

import java.util.Scanner;
public class Exercicio_5 {
	
	public static void main (String [] args) {
		
		Scanner leitura = new Scanner(System.in);
		
		double valorCompra;
		double valorDesc;
	
		
		System.out.print("Informe o valor da compra: ");
		valorCompra = leitura.nextDouble();
		
		
		if (valorCompra > 1000) {
			
			valorDesc =  valorCompra -(valorCompra*(10.0/100));
			System.out.print("O valor da compra com desconto de 10% é: R$" + valorDesc );
			
		} else if (valorCompra >= 500 && valorCompra <= 1000) {
			
			valorDesc =  valorCompra -(valorCompra*(5.0/100));
			System.out.print("O valor da compra com desconto de 5% é: R$" + valorDesc );
			
			
		}
		
		else if (valorCompra < 500) {
			
	
			System.out.print("Não há descontos para esse valor, o valor a ser pago é: R$" +valorCompra);
			
			
		}
		
		leitura.close();
		
	}

}
