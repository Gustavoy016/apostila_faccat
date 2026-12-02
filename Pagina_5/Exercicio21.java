import java.util.Scanner;

public class Exercicio21 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Hora de início: ");
        int inicio = entrada.nextInt();
        System.out.print("Hora de fim: ");
        int fim = entrada.nextInt();

        int duracao = fim - inicio;
        if (duracao <= 0) {
            duracao += 24;
        }
        System.out.println("Duração em horas: " + duracao);

        entrada.close();
    }
}
