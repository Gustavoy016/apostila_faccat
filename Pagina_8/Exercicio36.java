import java.util.Scanner;

public class Exercicio36 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Idade do primeiro homem: ");
        int homem1 = entrada.nextInt();
        System.out.print("Idade do segundo homem: ");
        int homem2 = entrada.nextInt();
        System.out.print("Idade da primeira mulher: ");
        int mulher1 = entrada.nextInt();
        System.out.print("Idade da segunda mulher: ");
        int mulher2 = entrada.nextInt();

        int soma = Math.max(homem1, homem2) + Math.min(mulher1, mulher2);
        int produto = Math.min(homem1, homem2) * Math.max(mulher1, mulher2);
        System.out.println("Soma: " + soma);
        System.out.println("Produto: " + produto);

        entrada.close();
    }
}
