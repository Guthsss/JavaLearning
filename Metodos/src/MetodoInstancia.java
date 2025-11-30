public class MetodoInstancia {
    // Atributo de instância (cada objeto tem o seu)
    private int valorBase;

    // Construtor: inicializa o objeto
    public MetodoInstancia(int valorBase) {
        this.valorBase = valorBase;
    }

    // Método de INSTÂNCIA: precisa de um objeto para ser chamado
    public int somarComBase(int x) {
        // Usa o valorBase específico daquele objeto
        return this.valorBase + x;
    }

    public static void main(String[] args) {
        MetodoInstancia obj = new MetodoInstancia(10);
        int resultado = obj.somarComBase(5);
        System.out.println("Soma com base (instância): " + resultado);
    }
}
