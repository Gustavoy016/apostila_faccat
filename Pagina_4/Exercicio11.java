import java.util.Scanner;

public class Exercicio11 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Carros vendidos: ");
        int carros = entrada.nextInt();
        System.out.print("Valor total das vendas: ");
        double vendas = entrada.nextDouble();
        System.out.print("Salário fixo: ");
        double fixo = entrada.nextDouble();
        System.out.print("Comissão por carro: ");
        double comissao = entrada.nextDouble();

        double salario = fixo + carros * comissao + vendas * 0.05;
        System.out.printf("Salário final: R$ %.2f%n", salario);

        entrada.close();
    }
}
