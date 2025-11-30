public class Matriz {
    public static void main(String[] args) {
        // Matriz guarda valores em linhas e colunas (tabela)
        int[][] matriz = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };

        // FOR duplo: percorre cada linha e depois cada coluna
        System.out.println("Matriz com for:");
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }

        // FOR-EACH duplo para matriz: percorre linha (vetor) e valor dentro da linha
        System.out.println("\nMatriz com for-each:");
        for (int[] linha : matriz) {      // cada 'linha' é um vetor
            for (int valor : linha) {     // percorre valores da linha
                System.out.print(valor + " ");
            }
            System.out.println();
        }
    }
}
