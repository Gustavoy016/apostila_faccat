import java.util.Scanner;

public class Exercicio28 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Primeiro valor: ");
        double primeiro = entrada.nextDouble();
        System.out.print("Segundo valor: ");
        double segundo = entrada.nextDouble();
        System.out.print("Terceiro valor: ");
        double terceiro = entrada.nextDouble();

        double maior = primeiro;
        if (segundo > maior) {
            maior = segundo;
        }
        if (terceiro > maior) {
            maior = terceiro;
        }
        System.out.println(maior);

        entrada.close();
    }
}
