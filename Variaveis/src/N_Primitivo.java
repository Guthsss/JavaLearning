public class N_Primitivo {
    public static void main(String[] args) {
        // String é um tipo não primitivo que representa texto
        // Ele é um OBJETO, tem vários métodos (length, toUpperCase, etc.)
        String nome = "João Silva";

        System.out.println("Nome: " + nome);
        System.out.println("Tamanho: " + nome.length());      // quantidade de caracteres
        System.out.println("Maiúsculo: " + nome.toUpperCase());
    }
}
