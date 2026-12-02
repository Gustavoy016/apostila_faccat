import java.util.Scanner;

public class Exercicio40 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Nome do produto: ");
        String produto = entrada.nextLine();
        System.out.print("Quantidade: ");
        int quantidade = entrada.nextInt();
        System.out.print("Preço unitário: ");
        double preco = entrada.nextDouble();

        double total = quantidade * preco;
        double taxa;
        if (quantidade <= 5) {
            taxa = 0.02;
        } else if (quantidade <= 10) {
            taxa = 0.03;
        } else {
            taxa = 0.05;
        }
        double desconto = total * taxa;
        System.out.println(produto);
        System.out.printf("Total: R$ %.2f%n", total);
        System.out.printf("Desconto: R$ %.2f%n", desconto);
        System.out.printf("Total a pagar: R$ %.2f%n", total - desconto);

        entrada.close();
    }
}
