package AssociacaoUnidirecional;

public class Main {
    public static void main(String[] args) {
        Endereco end = new Endereco("Rua A", "Mafra");
        Pessoa p = new Pessoa("João", end); // só Pessoa conhece Endereco

        p.mostrarDados();
        // A partir do Endereco, não tem como chegar em Pessoa (unidirecional)
    }
}
