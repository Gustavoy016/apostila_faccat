import java.util.Scanner;

public class Exercicio33 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Primeiro valor: ");
        double primeiro = entrada.nextDouble();
        System.out.print("Segundo valor: ");
        double segundo = entrada.nextDouble();

        if (primeiro == segundo) {
            System.out.println("Números iguais");
        } else if (primeiro > segundo) {
            System.out.println("Primeiro é maior");
        } else {
            System.out.println("Segundo maior");
        }

        entrada.close();
    }
}
