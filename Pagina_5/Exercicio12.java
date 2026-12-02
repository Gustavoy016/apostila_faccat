import java.util.Scanner;

public class Exercicio12 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Temperatura em Fahrenheit: ");
        double fahrenheit = entrada.nextDouble();

        double celsius = (fahrenheit - 32) * 5 / 9;
        System.out.printf("Temperatura: %.2f °C%n", celsius);

        entrada.close();
    }
}
