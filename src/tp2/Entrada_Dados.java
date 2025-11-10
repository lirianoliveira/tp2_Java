package tp2;

import java.util.Scanner;

public class Entrada_Dados {
	
	public static void main (String[] args) {
		Scanner leitura = new Scanner(System.in);
		
		String nome;
		String nomeMae;
		String nomePai;
		int idade;
		
		
		System.out.print("Informe seu nome completo: ");
		nome = leitura.nextLine();
		
		System.out.print("Informe sua idade: ");
		idade = leitura.nextInt();
		
		leitura.nextLine();
		
		
		System.out.print("Informe o nome completo da sua mãe: ");
		nomeMae = leitura.nextLine();
		
		
		System.out.print("Informe o nome completo do seu pai: ");
		nomePai = leitura.nextLine();
		
		

		
		
		System.out.println("O seu nome é: " +nome);
		System.out.println("Você tem: " +idade + " anos");
		System.out.println("O nome da sua mãe é: " +nomeMae);
		System.out.println("O seu nome do seu pai é:  " +nomePai);
		
		
		if (nome.length() > nomeMae.length() || nome.length() > nomePai.length() ) {
			System.out.print("\n O nome do filho tem mais letras que o nome da mãe ou do pai");
		}
		else {
			System.out.print("\n O nome do filho não tem mais letras que o nome da mãe ou do pai.");
		}
			
	
		leitura.close();	
		
	}
	
}


//Crie um programa em Java que solicite ao usuário seu nome completo, idade, nome da mãe e nome do pai. O programa deve exibir as informações de forma organizada e verificar se o nome do usuário tem mais letras que o nome da mãe ou do pai.
//
//Observações:
//
//Utilize a classe Scanner para capturar todas as entradas do usuário.
//Compare os tamanhos das strings para determinar o nome mais longo.
//Considerações:
//
//Uso correto da classe Scanner para entrada de dados.
//Comparação correta do tamanho das strings.
//Exibição organizada das informações.