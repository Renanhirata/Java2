import java.util.ArrayList;
public class Ex001 {
    public static void main(String[] args){

        ArrayList<Integer> numeros = new ArrayList<>();

        numeros.add(1);
        numeros.add(2);
        numeros.add(3);
        numeros.add(4);
        numeros.add(5);
        numeros.add(6);
        numeros.add(7);
        numeros.add(8);
        numeros.add(9);
        numeros.add(10);

        System.out.println("Números padrões: " + numeros);

        int fator = 2;

        for(int i=0; i<numeros.size(); i++){
            numeros.set(i, numeros.get(i) * fator);
        }

        System.out.println("Números multiplicados: " + numeros);

    }
}