import java.util.Scanner;

public class Exercicio18 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Ano atual: ");
        int anoAtual = entrada.nextInt();
        System.out.print("Ano de nascimento: ");
        int nascimento = entrada.nextInt();

        if (anoAtual - nascimento >= 16) {
            System.out.println("Poderá votar este ano.");
        } else {
            System.out.println("Ainda não poderá votar.");
        }

        entrada.close();
    }
}
