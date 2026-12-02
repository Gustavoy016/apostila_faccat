import java.util.Scanner;

public class Exercicio24 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Salário fixo: ");
        double fixo = entrada.nextDouble();
        System.out.print("Total das vendas: ");
        double vendas = entrada.nextDouble();

        double comissao = vendas * 0.03;
        if (vendas > 1500) {
            comissao = 1500 * 0.03 + (vendas - 1500) * 0.05;
        }
        System.out.printf("Salário total: R$ %.2f%n", fixo + comissao);

        entrada.close();
    }
}
