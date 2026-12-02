import java.util.Scanner;

public class Exercicio23 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Nome: ");
        String nome = entrada.nextLine();
        System.out.print("Altura em metros: ");
        double altura = entrada.nextDouble();
        System.out.print("Sexo (M/F): ");
        String sexo = entrada.next();

        double peso;
        if (sexo.equalsIgnoreCase("M")) {
            peso = 72.7 * altura - 58;
        } else if (sexo.equalsIgnoreCase("F")) {
            peso = 62.1 * altura - 44.7;
        } else {
            System.out.println("Informe M ou F.");
            return;
        }
        System.out.printf("%s: %.2f kg%n", nome, peso);

        entrada.close();
    }
}
