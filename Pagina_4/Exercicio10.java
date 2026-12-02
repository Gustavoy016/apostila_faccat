import java.util.Scanner;

public class Exercicio10 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Custo de fábrica: ");
        double custo = entrada.nextDouble();

        double distribuidor = custo * 0.28;
        double impostos = custo * 0.45;
        System.out.printf("Custo final: R$ %.2f%n", custo + distribuidor + impostos);

        entrada.close();
    }
}
