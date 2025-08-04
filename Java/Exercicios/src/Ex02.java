import java.util.Scanner;
public class Ex02 {
    public static void main (String[] args){
        Scanner ler = new Scanner(System.in);
        int a, b, c;

        System.out.print("Infome o primeiro valor: ");
        a = ler.nextInt();

        System.out.print("Infome o segundo valor: ");
        b = ler.nextInt();

        System.out.print("Infome o terceiro valor: ");
        c = ler.nextInt();

        if(a >= b && a >= c) {
            System.out.println("O primeiro número é o maior " + a);
        }else if(b >= a && b >= c) {
            System.out.println("O segundo número é o maior " +b);
        }else{
            System.out.println("O terceiro número é o maior " +c);
        }
    }
}