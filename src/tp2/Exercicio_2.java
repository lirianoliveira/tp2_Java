package tp2;

import java.util.Scanner;

public class Exercicio_2 {

	
	
	public static void main (String[] args) {
	
	Scanner leitura = new Scanner(System.in);
	
	double primeiraNota;
	double segundaNota;
	double terceiraNota;
	double quartaNota;
	
	double media;
	
	System.out.print("Informe a nota do primeiro bimestre: ");
	primeiraNota = leitura.nextDouble();
	

	System.out.print("Informe a nota do segundo bimestre: ");
	segundaNota = leitura.nextDouble();
	

	System.out.print("Informe a nota do terceiro bimestre: ");
	terceiraNota = leitura.nextDouble();
	

	System.out.print("Informe a nota do quarto bimestre: ");
	quartaNota = leitura.nextDouble();
	
	media = (primeiraNota + segundaNota + terceiraNota + quartaNota) /4;
	
	if (media >= 7) {
		System.out.println("A sua média bimestral foi " + media + "\nParabéns, você está aprovado!");
	} else if (media == 5 && media <= 6.9) { 
		
		System.out.println("A sua média bimestral foi " + media + "\nVocê ficou abaixo da média para aprovação, está de recuperação. ");
		
	} else {
		
		System.out.println("A sua média bimestral foi " + media + "\nVocê ficou abaixo da média para aprovação, está reprovado. ");
		
		
	}
	
	leitura.close();	
	
	}
}




//
//Desenvolva um programa que solicite ao usuário quatro notas bimestrais. O programa deve calcular a média e informar se o usuário foi aprovado (média >= 7), está em recuperação (média entre 5 e 6.9) ou foi reprovado (média < 5). 
//
//Observações:
//
//Utilize a classe Scanner para entrada de dados.
//Realize o cálculo da média aritmética.
//Exiba uma mensagem personalizada com o resultado.
//Considerações:
//
//Uso correto da classe Scanner.
//Cálculo correto da média.
//Verificação correta das condições para aprovação, recuperação e reprovação.