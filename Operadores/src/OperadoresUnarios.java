public class OperadoresUnarios {
    public static void main(String[] args) {
        int n = 5;

        n++;      // 6
        System.out.println("Depois de n++: " + n);

        --n;      // 5
        System.out.println("Depois de --n: " + n);

        int positivo = +n;
        int negativo = -n;

        System.out.println("Positivo: " + positivo);
        System.out.println("Negativo: " + negativo);
    }
}