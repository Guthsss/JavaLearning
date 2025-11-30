package AssociacaoBidirecional;

// Endereco guarda referência de Pessoa (lado inverso da associação)
public class Endereco {
    private String rua;
    private String cidade;
    private Pessoa morador; // associação de volta

    public Endereco(String rua, String cidade) {
        this.rua = rua;
        this.cidade = cidade;
    }

    public void setMorador(Pessoa morador) {
        this.morador = morador;
    }

    public Pessoa getMorador() {
        return morador;
    }

    public String getRua() {
        return rua;
    }

    public String getCidade() {
        return cidade;
    }
}