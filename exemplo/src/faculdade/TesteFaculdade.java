package faculdade;

import java.util.Scanner;

public class TesteFaculdade {

	public static void main(String[] args) {
		Faculdade a1 = new Faculdade ();		
		Scanner ler = new Scanner(System.in);
		String nomeAlu;
		String cursoAlu;
		double notaAlu;
		int RAlu;
		double mensa;
		
		
		System.out.println("Informe seu nome: ");
		nomeAlu = ler.nextLine();

		
		System.out.println("Informe seu curso: ");
		cursoAlu = ler.nextLine();

		System.out.println("Informe sua nota: ");
		notaAlu = ler.nextDouble();
		
		System.out.println("Informe seu RA: ");
		RAlu = ler.nextInt();
		ler.nextLine();
		
		System.out.println("Informe a mensalidade: ");
		mensa = ler.nextDouble();


		a1.setNome(nomeAlu);
		a1.setCurso(cursoAlu);
		a1.setNota(notaAlu);
		a1.setRA(RAlu);
		a1.setMensalidade(mensa);
		a1.calculaNota();
		
		System.out.println("O nome é: " + a1.getNome());
		System.out.println("O curso é: " + a1.getCurso());
		System.out.println("A note é: " + a1.getNota());
		System.out.println("O RA é: " + a1.getRA());
		System.out.println("A mensalidade é: " + a1.getMensalidade());
		
		
		
	}

}
