package AssociacaoUnidirecional;

// Pessoa TEM um Endereco (has-a)
// Mas Endereco NÃO guarda referência de Pessoa
public class Pessoa {
    private String nome;
    private Endereco endereco; // associação unidirecional

    public Pessoa(String nome, Endereco endereco) {
        this.nome = nome;
        this.endereco = endereco;
    }

    public void mostrarDados() {
        System.out.println("Nome: " + nome);
        System.out.println("Endereço: "
                + endereco.getRua() + " - " + endereco.getCidade());
    }
}
