package foreach;

import java.util.ArrayList;
import java.util.Arrays;

public class exemplo2 {
public static void main(String[] args) {
	

	String[] disciplinas = {"matematica", "filosofia", "historia", "fisica"};
	ArrayList<String> novaListas = new ArrayList<String>(Arrays.asList(disciplinas));
	novaListas.add("geografia");
	novaListas.add("lingua inglesa");
	
	for (String i: novaListas)
	{
		System.out.println("Disciplinas:" +i);
	}

}
}