import java.util.Scanner;

public class Exercicio09 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Salário atual: ");
        double salario = entrada.nextDouble();
        System.out.print("Reajuste em porcentagem: ");
        double reajuste = entrada.nextDouble();

        double novoSalario = salario + salario * reajuste / 100;
        System.out.printf("Novo salário: R$ %.2f%n", novoSalario);

        entrada.close();
    }
}
