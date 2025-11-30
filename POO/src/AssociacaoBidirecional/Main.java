package AssociacaoBidirecional;

public class Main {
    public static void main(String[] args) {
        Pessoa p = new Pessoa("Maria");
        Endereco e = new Endereco("Rua B", "Joinville");

        // Liga os dois lados (cuidado: você precisa manter coerente)
        p.setEndereco(e);
        e.setMorador(p);

        System.out.println("Pessoa: " + p.getNome());
        System.out.println("Rua: " + p.getEndereco().getRua());

        System.out.println("Morador do endereço: " + e.getMorador().getNome());
    }
}