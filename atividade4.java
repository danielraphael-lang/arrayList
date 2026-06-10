package foreach;


import java.util.ArrayList;
import java.util.Scanner;

public class atividade4 {
public static void main(String[] args) {
	
	Scanner ler = new Scanner(System.in);
	ArrayList<Integer> numeros= new ArrayList<>();
	
	int soma=0;
	
	numeros.add(10);
	numeros.add(20);
	numeros.add(30);
	numeros.add(40);
	numeros.add(50);
	
	for(int i=0; i< numeros.size(); i ++) {
	soma=+numeros.get(i);
	}
	System.out.println("a soma é" +soma);
}

    

	
}

   


	


