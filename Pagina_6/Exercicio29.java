import java.util.Scanner;

public class Exercicio29 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Primeiro valor: ");
        double primeiro = entrada.nextDouble();
        System.out.print("Segundo valor: ");
        double segundo = entrada.nextDouble();
        System.out.print("Terceiro valor: ");
        double terceiro = entrada.nextDouble();

        if (primeiro < segundo && primeiro < terceiro) {
            System.out.println(segundo + terceiro);
        } else if (segundo < terceiro) {
            System.out.println(primeiro + terceiro);
        } else {
            System.out.println(primeiro + segundo);
        }

        entrada.close();
    }
}
