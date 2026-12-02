import java.util.Scanner;

public class Exercicio38 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Código de usuário: ");
        int codigo = entrada.nextInt();

        if (codigo != 1234) {
            System.out.println("Usuário inválido!");
        } else {
            System.out.print("Senha: ");
            int senha = entrada.nextInt();
            if (senha == 9999) {
                System.out.println("Acesso permitido");
            } else {
                System.out.println("Senha incorreta");
            }
        }

        entrada.close();
    }
}
