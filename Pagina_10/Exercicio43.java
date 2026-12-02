public class Exercicio43 {
    public static void main(String[] args) {
        System.out.println("A\tB\tC\tMensagem");
        mostrarLinha(1, 2, 3);
        mostrarLinha(3, 4, 5);
        mostrarLinha(2, 2, 4);
        mostrarLinha(4, 4, 4);
        mostrarLinha(5, 3, 3);
    }

    static void mostrarLinha(int a, int b, int c) {
        String mensagem;
        if (a < b + c && b < a + c && c < a + b) {
            if (a == b && b == c) {
                mensagem = "Triângulo Equilátero";
            } else if (a == b || b == c || a == c) {
                mensagem = "Triângulo Isósceles";
            } else {
                mensagem = "Triângulo Escaleno";
            }
        } else {
            mensagem = "Não é possível formar um triângulo";
        }
        System.out.printf("%d\t%d\t%d\t%s%n", a, b, c, mensagem);
    }
}
