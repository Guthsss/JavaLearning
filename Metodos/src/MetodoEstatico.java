public class MetodoEstatico {
    // Método ESTÁTICO: não precisa de objeto para ser chamado
    // Está ligado à CLASSE, não a uma instância
    public static int somar(int a, int b) {
        return a + b;
    }

    public static void main(String[] args) {
        // Chamada direta, sem criar objeto
        int resultado = MetodoEstatico.somar(5, 3);
        System.out.println("Soma (estático): " + resultado);
    }
}
