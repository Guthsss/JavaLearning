public class LoopAninhado {
    public static void main(String[] args) {
        // Tabuada de 3 usando loops aninhados
        int numero = 3;
        for (int i = 1; i <= 10; i++) { // linha da tabuada
            for (int j = 1; j <= 10; j++) { // coluna da tabuada
                if (j == 1) {
                    System.out.print(i + " x " + numero + " = " + (i * numero));
                } else {
                    System.out.print(" | " + (i * numero));
                }
            }
            System.out.println(); // nova linha após cada linha da tabuada
        }

        // Quadrado de asteriscos 5x5
        System.out.println("\nQuadrado 5x5:");
        for (int linha = 1; linha <= 5; linha++) {
            for (int coluna = 1; coluna <= 5; coluna++) {
                System.out.print("* ");
            }
            System.out.println(); // quebra de linha
        }
    }
}
