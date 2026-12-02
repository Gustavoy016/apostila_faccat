import java.util.Scanner;

public class Exercicio25 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Número da conta: ");
        String conta = entrada.next();
        System.out.print("Saldo: ");
        double saldo = entrada.nextDouble();
        System.out.print("Débito: ");
        double debito = entrada.nextDouble();
        System.out.print("Crédito: ");
        double credito = entrada.nextDouble();

        double saldoAtual = saldo - debito + credito;
        System.out.printf("Conta %s | Saldo atual: R$ %.2f%n", conta, saldoAtual);
        if (saldoAtual >= 0) {
            System.out.println("Saldo Positivo");
        } else {
            System.out.println("Saldo Negativo");
        }

        entrada.close();
    }
}
