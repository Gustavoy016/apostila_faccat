import java.util.Scanner;

public class Exercicio32 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Primeiro time: ");
        String time1 = entrada.nextLine();
        System.out.print("Segundo time: ");
        String time2 = entrada.nextLine();
        System.out.print("Gols do primeiro time: ");
        int gols1 = entrada.nextInt();
        System.out.print("Gols do segundo time: ");
        int gols2 = entrada.nextInt();

        if (gols1 > gols2) {
            System.out.println(time1);
        } else if (gols2 > gols1) {
            System.out.println(time2);
        } else {
            System.out.println("EMPATE");
        }

        entrada.close();
    }
}
