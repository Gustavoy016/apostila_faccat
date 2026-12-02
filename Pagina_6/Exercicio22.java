import java.util.Scanner;

public class Exercicio22 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Horas trabalhadas no mês: ");
        double horas = entrada.nextDouble();
        System.out.print("Salário por hora: ");
        double valorHora = entrada.nextDouble();

        double salario = horas * valorHora;
        if (horas > 160) {
            double horasExtras = horas - 160;
            salario = 160 * valorHora + horasExtras * valorHora * 1.5;
        }
        System.out.printf("Salário total: R$ %.2f%n", salario);

        entrada.close();
    }
}
