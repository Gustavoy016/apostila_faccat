import java.util.Scanner;

public class Exercicio37 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Quilos de morangos: ");
        double morangos = entrada.nextDouble();
        System.out.print("Quilos de maçãs: ");
        double macas = entrada.nextDouble();

        double precoMorango = 2.50;
        double precoMaca = 1.80;
        if (morangos > 5) {
            precoMorango = 2.20;
        }
        if (macas > 5) {
            precoMaca = 1.50;
        }
        double total = morangos * precoMorango + macas * precoMaca;
        if (morangos + macas > 8 || total > 25) {
            total = total - total * 0.10;
        }
        System.out.printf("Total: R$ %.2f%n", total);

        entrada.close();
    }
}
