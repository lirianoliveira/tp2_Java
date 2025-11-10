package tp2;
import java.util.Scanner;

public class Exercicio_7 {
	
	public static void main (String[] args) {
		

		Scanner leitura = new Scanner(System.in);
		
		double salarioBruto;
		double salarioDesc;
		System.out.print("Informe o seu salário bruto anual: ");
		salarioBruto = leitura.nextDouble();
		
		
		if(salarioBruto <= 33880) {
			
			System.out.print("Está isento do imposto de renda");
		} else if (salarioBruto >= 33888.01 && salarioBruto <= 40584.00) {
			
			salarioDesc = salarioBruto - (salarioBruto*(7.5/100));
			System.out.print("O valor liquido do salário, apos pagamento do imposto, considerando a aliquota de 7.5% é: R$" +salarioDesc);
			
		}
		else if (salarioBruto >= 40584.01 && salarioBruto <= 54000.00) {
			
			salarioDesc = salarioBruto - (salarioBruto*(15.0/100));
			System.out.print("O valor liquido do salário, apos pagamento do imposto, considerando a aliquota de 15% é: R$" +salarioDesc);
			
		}
		else if (salarioBruto >= 54000.01 && salarioBruto <= 68400.00) {
	
	salarioDesc = salarioBruto - (salarioBruto*(22.5/100));
	System.out.print("O valor liquido do salário, apos pagamento do imposto, considerando a aliquota de 22.5% é: R$" +salarioDesc);
	
}
		else if (salarioBruto > 68400 ) {
			
			salarioDesc = salarioBruto - (salarioBruto*(27.5/100));
			System.out.print("O valor liquido do salário, apos pagamento do imposto, considerando a aliquota de 27.5% é: R$" +salarioDesc);
			
		}
		
		leitura.close();
		
		
	}

}

