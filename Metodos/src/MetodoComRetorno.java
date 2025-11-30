public class MetodoComRetorno {
    // Método que RECEBE parâmetros e DEVOLVE um valor (return)
    public static double calcularMedia(double n1, double n2, double n3) {
        double soma = n1 + n2 + n3;
        return soma / 3.0; // retorna a média
    }

    public static void main(String[] args) {
        double media = calcularMedia(7.5, 8.0, 6.0);
        System.out.println("Média: " + media);
    }
}
