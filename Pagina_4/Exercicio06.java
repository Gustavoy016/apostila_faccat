import java.util.Scanner;

public class Exercicio06 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Base: ");
        double base = entrada.nextDouble();
        System.out.print("Altura: ");
        double altura = entrada.nextDouble();

        System.out.println("Área: " + (base * altura));

        entrada.close();
    }
}
