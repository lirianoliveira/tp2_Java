package tp2;
import java.util.Scanner;
public class Exercicio_9 {
	
	public static void main (String [] args) {
		
		Scanner leitura = new Scanner(System.in);
		
		String usuario;
		String senha;
		String confirmaSenha;
		
		
		System.out.print("Informe o seu usuário: ");
		usuario =  leitura.nextLine();
		
		
		System.out.print("Informe uma senha para cadastro: ");
		senha =  leitura.nextLine();
		
		
		
		do  {
			
			System.out.print("Informe novamente a senha para confirmar: ");
			confirmaSenha =  leitura.nextLine();
			
			if(confirmaSenha.equals(senha)) {
				
				System.out.print("Senha correta, acesso permitido!");
				
			} else {
				System.out.print("\nSenha incorreta, acesso negado, tente novamente\n");
				
			}
			
		
		} while (!confirmaSenha.equals(senha));

		leitura.close();
	}

	
}
