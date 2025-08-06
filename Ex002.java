import java.util.ArrayList;
import java.util.Scanner;
public class Ex002 {
    public static void main(String[] args){
        Scanner ler = new Scanner(System.in);
        ArrayList <String> nomes = new ArrayList<String>();

        for(int i = 0; i < 5; i++){
            System.out.println("Insira o " + i + "Â° nomes: ");
            String nome = ler.nextLine();
            nomes.add(nome);
        }

        ArrayList<String> nomesInversos = new ArrayList<>();
        for (int i = nomes.size() - 1; i>=0; i--){
            nomesInversos.add(nomes.get(i));
        }


        System.out.println(nomes);
        System.out.println(nomesInversos);
    }
}