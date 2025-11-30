public class Vetor {
    public static void main(String[] args) {
        // Vetor guarda vários valores do mesmo tipo em linha única
        int[] notas = {7, 8, 9, 6, 10};

        // FOR normal: usa índice para acessar cada posição do vetor
        System.out.println("Vetor com for:");
        for (int i = 0; i < notas.length; i++) {
            System.out.println("notas[" + i + "] = " + notas[i]);
        }

        // FOR-EACH: percorre todos os elementos do vetor, sem precisar de índice
        System.out.println("\nVetor com for-each:");
        for (int nota : notas) {
            System.out.println("Nota = " + nota);
        }
    }
}
