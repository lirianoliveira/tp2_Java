package tp2;

import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class Exercicio_4 {

	public static void main (String [] args) {
		
		
		Scanner leitura = new Scanner(System.in);
		
		DateTimeFormatter formatoData = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		String data;
		
		
		System.out.print("Informe a data de seu nascimento, no seguinte formato dd/MM/yyyy: ");
		data = leitura.nextLine();
		
		LocalDate dataAtual = LocalDate.now();
		
		LocalDate dataFormatadaNascimento = LocalDate.parse(data, formatoData);
		
	
		
		long diasNascimento = ChronoUnit.DAYS.between(dataFormatadaNascimento, dataAtual);
		
		System.out.print("Sua idade em dias é: " + diasNascimento +" dias");
		
		leitura.close();
		
		
	
		
	}
}
