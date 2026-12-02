import java.util.Scanner;

public class Exercicio16 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Quantidade de maçãs: ");
        int quantidade = entrada.nextInt();

        double preco = 1.00;
        if (quantidade < 12) {
            preco = 1.30;
        }
        System.out.printf("Total: R$ %.2f%n", quantidade * preco);

        entrada.close();
    }
}
