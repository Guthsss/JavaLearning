public class LoopArrays {
    public static void main(String[] args) {
        // Array de notas
        double[] notas = {7.5, 8.0, 6.5, 9.0, 5.5};
        int tamanho = notas.length;

        // 1) Somar todas as notas
        double soma = 0;
        for (int i = 0; i < tamanho; i++) {
            soma += notas[i];
        }
        System.out.println("Soma total: " + soma);

        // 2) Encontrar a maior nota
        double maior = notas[0];
        for (int i = 1; i < tamanho; i++) {
            if (notas[i] > maior) {
                maior = notas[i];
            }
        }
        System.out.println("Maior nota: " + maior);

        // 3) Verificar se existe nota >= 7
        boolean temAprovado = false;
        for (int i = 0; i < tamanho; i++) {
            if (notas[i] >= 7) {
                temAprovado = true;
                break; // sai do loop assim que encontra
            }
        }
        System.out.println("Tem aluno aprovado? " + temAprovado);
    }
}
