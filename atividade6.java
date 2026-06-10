package foreach;

import java.util.ArrayList;
import java.util.Scanner;

public class atividade6 {
public static void main(String[] args) {
	
	ArrayList<Integer> numeros= new ArrayList<>();
	Scanner ler = new Scanner(System.in);
	
    boolean todosPositivos = true;

    
    for (int i = 0; i < 5; i++) {
        System.out.print("Digite um número: ");
        numeros.add(ler.nextInt());
    }

  
    for (int numero : numeros) {
        if (numero < 0) {
            todosPositivos = false;
            break;
        }
    }

    if (todosPositivos) {
        System.out.println("Todos os números são positivos.");
    } else {
        System.out.println("Nem todos os números são positivos.");
    }

    ler.close();
}

}

