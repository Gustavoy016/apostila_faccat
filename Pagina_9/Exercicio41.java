import java.util.Scanner;

public class Exercicio41 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Primeira nota: ");
        double nota1 = entrada.nextDouble();
        System.out.print("Segunda nota: ");
        double nota2 = entrada.nextDouble();
        System.out.print("Terceira nota: ");
        double nota3 = entrada.nextDouble();
        System.out.print("Média dos exercícios: ");
        double exercicios = entrada.nextDouble();

        double media = (nota1 + nota2 * 2 + nota3 * 3 + exercicios) / 7;
        String conceito;
        if (media >= 9) {
            conceito = "A";
        } else if (media >= 7.5) {
            conceito = "B";
        } else if (media >= 6) {
            conceito = "C";
        } else {
            conceito = "D";
        }
        System.out.printf("Média: %.2f%n", media);
        System.out.println("Conceito: " + conceito);

        entrada.close();
    }
}
