import java.util.Scanner;

public class Exercicio31 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Lado A: ");
        double a = entrada.nextDouble();
        System.out.print("Lado B: ");
        double b = entrada.nextDouble();
        System.out.print("Lado C: ");
        double c = entrada.nextDouble();

        if (a < b + c && b < a + c && c < a + b) {
            System.out.println("Formam um triângulo.");
        } else {
            System.out.println("Não formam um triângulo.");
        }

        entrada.close();
    }
}
