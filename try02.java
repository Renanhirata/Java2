import java.util.Scanner;
public class try02 {

    public static void main(String[] args){
        Scanner ler = new Scanner(System.in);
        int a,b, c;

        a = 10;

        System.out.println("Digite um número: ");
        b = ler.nextInt();

        try{
            c = a/b;
            System.out.println("Valor de C: " +c);
        }catch(Exception error){
            System.out.println("Não existe divisão por zero!");
        }
    }
}
