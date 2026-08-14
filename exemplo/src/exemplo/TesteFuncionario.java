package exemplo;

import java.util.Scanner;

public class TesteFuncionario {

	public static void main(String[] args) {
		
		Funcionario f1 = new Funcionario ();
		
		Scanner ler = new Scanner(System.in);
		String funNome;
		int idadeFun;
		String emailFun;
		
		
		System.out.println("Informe seu nome: ");
		funNome = ler.nextLine();

		System.out.println("Informe sua idade: ");
		idadeFun = ler.nextInt();
		ler.nextLine();
		
		System.out.println("Informe seu email: ");
		emailFun = ler.nextLine();
		
	
		f1.setNome(funNome);
		f1.setIdade(idadeFun);
		f1.setEmail(emailFun);
		
		System.out.println("O nome é: " + f1.getNome());
		System.out.println("A idade é: " + f1.getIdade());
		System.out.println("O email é: " + f1.getEmail());
		
		
		
		
		
		
	}

}
