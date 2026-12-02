import java.util.Scanner;

public class Exercicio19 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Primeiro valor: ");
        double primeiro = entrada.nextDouble();
        System.out.print("Segundo valor: ");
        double segundo = entrada.nextDouble();

        if (primeiro > segundo) {
            System.out.println(primeiro);
        } else {
            System.out.println(segundo);
        }

        entrada.close();
    }
}
