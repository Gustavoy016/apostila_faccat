import java.util.Scanner;

public class Exercicio05 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Número inteiro: ");
        int numero = entrada.nextInt();

        System.out.println("Antecessor: " + (numero - 1));

        entrada.close();
    }
}
