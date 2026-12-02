import java.util.Scanner;

public class Exercicio30 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Primeiro valor: ");
        double primeiro = entrada.nextDouble();
        System.out.print("Segundo valor: ");
        double segundo = entrada.nextDouble();
        System.out.print("Terceiro valor: ");
        double terceiro = entrada.nextDouble();

        double auxiliar;
        if (primeiro > segundo) {
            auxiliar = primeiro;
            primeiro = segundo;
            segundo = auxiliar;
        }
        if (segundo > terceiro) {
            auxiliar = segundo;
            segundo = terceiro;
            terceiro = auxiliar;
        }
        if (primeiro > segundo) {
            auxiliar = primeiro;
            primeiro = segundo;
            segundo = auxiliar;
        }
        System.out.println(primeiro + " " + segundo + " " + terceiro);

        entrada.close();
    }
}
