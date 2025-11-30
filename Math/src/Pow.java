public class Pow {
    public static void main(String[] args) {
        double base = 2.0;
        double expoente = 5.0;

        // Math.pow(base, expoente) retorna base ^ expoente
        double resultado = Math.pow(base, expoente);

        System.out.println(base + " elevado a " + expoente + " = " + resultado);
    }
}