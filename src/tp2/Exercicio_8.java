package tp2;

import java.util.Scanner;
public class Exercicio_8 {
	
	public static void main (String [] args) {
		

		Scanner leitura = new Scanner(System.in);
		
		double primeiroLado;
		double segundoLado;
		double terceiroLado;
		
		System.out.println("Para saber se um triângulo é equilátero, isósceles ou escaleno, infome as medidas dos três lados");
		
		System.out.print("Informe a medida do primeiro lado: ");
		primeiroLado = leitura.nextDouble();
		
		System.out.print("Informe a medida do segundo lado: ");
		segundoLado = leitura.nextDouble();
		
		System.out.print("Informe a medida do terceiro lado: ");
		terceiroLado = leitura.nextDouble();
		if (primeiroLado == segundoLado  && segundoLado == terceiroLado) {
			
			System.out.print("É um triângulo equilátero");
			
		}
		
		else if (primeiroLado == segundoLado || primeiroLado== terceiroLado || segundoLado == terceiroLado) {
			
			System.out.print("É um triângulo isósceles");
		}
		
		else if (primeiroLado != segundoLado && primeiroLado != terceiroLado && segundoLado != terceiroLado) {
			
			System.out.print("É um triângulo escaleno");
		}
		
		leitura.close();
	
		
	}

}
