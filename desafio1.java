package quartafeira;

import java.util.Scanner;

public class desafio1 {

public static void main(String[] args) {
	//ENTRADA
	double n1, n2, n3, n4;
	
	Scanner ler = new Scanner (System.in); 
	
	System.out.println("informe a primeira nota");
	n1 = ler.nextDouble();
	
	System.out.println("informe a segunda nota");
	n2 = ler.nextDouble();
	
	System.out.println("informe a terceira nota");
	n3 = ler.nextDouble();
	
	System.out.println("informe a quarta nota");
	n4 = ler.nextDouble(); 
	ler.close();
	//TERMINOU A ENTRADA
	
	//PROCESSAMENTO
	double media = (n1+n2+n3+n4)/4;
	
	//SAIDA
	if ((n1+n2+n3+n4)/4 >= 6) {
		System.out.println("a media e: "+ media + "aprovado"); 
	
	}else {
	System.out.println("a media e: "+ media + "reprovado");
	
	} 
}
}

	

