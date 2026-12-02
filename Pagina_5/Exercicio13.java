import java.util.Scanner;

public class Exercicio13 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Primeira nota: ");
        double nota1 = entrada.nextDouble();
        System.out.print("Segunda nota: ");
        double nota2 = entrada.nextDouble();
        System.out.print("Terceira nota: ");
        double nota3 = entrada.nextDouble();

        double media = (nota1 * 2 + nota2 * 3 + nota3 * 5) / 10;
        System.out.println("Média final: " + media);

        entrada.close();
    }
}
