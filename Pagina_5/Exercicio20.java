import java.util.Scanner;

public class Exercicio20 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Primeiro valor: ");
        double primeiro = entrada.nextDouble();
        System.out.print("Segundo valor: ");
        double segundo = entrada.nextDouble();

        if (primeiro < segundo) {
            System.out.println(primeiro + " " + segundo);
        } else {
            System.out.println(segundo + " " + primeiro);
        }

        entrada.close();
    }
}
