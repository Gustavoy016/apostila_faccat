import java.util.Scanner;

public class Exercicio08 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Total de eleitores: ");
        int total = entrada.nextInt();
        System.out.print("Votos brancos: ");
        int brancos = entrada.nextInt();
        System.out.print("Votos nulos: ");
        int nulos = entrada.nextInt();
        System.out.print("Votos válidos: ");
        int validos = entrada.nextInt();

        if (total > 0) {
            System.out.printf("Brancos: %.2f%%%n", brancos * 100.0 / total);
            System.out.printf("Nulos: %.2f%%%n", nulos * 100.0 / total);
            System.out.printf("Válidos: %.2f%%%n", validos * 100.0 / total);
        } else {
            System.out.println("O total de eleitores deve ser positivo.");
        }

        entrada.close();
    }
}
