import java.util.Scanner;

public class Exercicio35 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Litros vendidos: ");
        double litros = entrada.nextDouble();
        System.out.print("Combustível (A/G): ");
        String tipo = entrada.next();

        double preco;
        double desconto;
        if (tipo.equalsIgnoreCase("A")) {
            preco = 2.90;
            desconto = 0.03;
            if (litros > 20) {
                desconto = 0.05;
            }
        } else if (tipo.equalsIgnoreCase("G")) {
            preco = 3.30;
            desconto = 0.04;
            if (litros > 20) {
                desconto = 0.06;
            }
        } else {
            System.out.println("Combustível inválido.");
            return;
        }
        double total = litros * preco;
        System.out.printf("Valor a pagar: R$ %.2f%n", total - total * desconto);

        entrada.close();
    }
}
