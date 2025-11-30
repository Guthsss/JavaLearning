public class MetodoSobrecarga {
    // MESMO NOME, parâmetros diferentes

    public static int somar(int a, int b) {
        return a + b;
    }

    public static int somar(int a, int b, int c) {
        return a + b + c;
    }

    public static double somar(double a, double b) {
        return a + b;
    }

    public static void main(String[] args) {
        System.out.println(somar(2, 3));        // chama (int, int)
        System.out.println(somar(2, 3, 4));     // chama (int, int, int)
        System.out.println(somar(2.5, 3.7));    // chama (double, double)
    }
}
