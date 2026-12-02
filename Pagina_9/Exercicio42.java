import java.time.Year;
import java.util.Scanner;

public class Exercicio42 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Código do empregado: ");
        String codigo = entrada.next();
        System.out.print("Ano de nascimento: ");
        int nascimento = entrada.nextInt();
        System.out.print("Ano de ingresso: ");
        int ingresso = entrada.nextInt();

        int anoAtual = Year.now().getValue();
        int idade = anoAtual - nascimento;
        int tempo = anoAtual - ingresso;
        System.out.println("Empregado: " + codigo);
        System.out.println("Idade em anos: " + idade);
        System.out.println("Anos de trabalho: " + tempo);
        if (idade >= 65 || tempo >= 30 || (idade >= 60 && tempo >= 25)) {
            System.out.println("Requerer aposentadoria");
        } else {
            System.out.println("Não requerer");
        }

        entrada.close();
    }
}
