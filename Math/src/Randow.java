public class Randow {
    public static void main(String[] args) {
        // Math.random() retorna um número ALEATÓRIO entre 0.0 e 1.0 (exclusivo em 1.0)
        double aleatorio = Math.random();

        System.out.println("Número aleatório entre 0.0 e 1.0: " + aleatorio);

        // Exemplo: inteiro aleatório entre 1 e 10
        int min = 1;
        int max = 10;
        int sorteado = (int) (Math.random() * (max - min + 1)) + min;

        System.out.println("Número aleatório entre " + min + " e " + max + ": " + sorteado);
    }
}
