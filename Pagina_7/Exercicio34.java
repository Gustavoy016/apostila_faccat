public class Exercicio34 {
    public static void main(String[] args) {
        System.out.println("X\tY\tZ\tResposta");
        mostrarLinha(3, 2);
        mostrarLinha(150, 3);
        mostrarLinha(7, -1);
        mostrarLinha(-2, 5);
        mostrarLinha(50, 3);
    }

    static void mostrarLinha(int x, int y) {
        int z = x * y + 5;
        String resposta;
        if (z <= 0) {
            resposta = "A";
        } else if (z <= 100) {
            resposta = "B";
        } else {
            resposta = "C";
        }
        System.out.printf("%d\t%d\t%d\t%s%n", x, y, z, resposta);
    }
}
