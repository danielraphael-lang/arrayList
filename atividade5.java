package foreach;

import java.util.ArrayList;
import java.util.Scanner;

public class atividade5 {
public static void main(String[] args) {
	
	  Scanner ler = new Scanner(System.in);
      ArrayList<Integer> numeros = new ArrayList<>();

      for (int i = 0; i < 5; i++) {
          System.out.print("Digite um número: ");
          numeros.add(ler.nextInt());
      }

      System.out.println("Números pares:");

      for (int numero : numeros) {
          if (numero % 2 == 0) {
              System.out.println(numero);
          }
      }

      ler.close();
}
}