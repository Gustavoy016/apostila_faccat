import java.util.Scanner;

public class Exercicio26 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Quantidade atual: ");
        int atual = entrada.nextInt();
        System.out.print("Quantidade máxima: ");
        int maxima = entrada.nextInt();
        System.out.print("Quantidade mínima: ");
        int minima = entrada.nextInt();

        double media = (maxima + minima) / 2.0;
        System.out.println("Quantidade média: " + media);
        if (atual >= media) {
            System.out.println("Não efetuar compra");
        } else {
            System.out.println("Efetuar compra");
        }

        entrada.close();
    }
}
