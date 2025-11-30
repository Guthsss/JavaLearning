public class MetodoGetterSetter {
    // Atributo privado: só a classe acessa diretamente
    private String nome;

    // Getter: devolve o valor do atributo
    public String getNome() {
        return nome;
    }

    // Setter: altera o valor do atributo
    public void setNome(String nome) {
        this.nome = nome;
    }

    public static void main(String[] args) {
        MetodoGetterSetter pessoa = new MetodoGetterSetter();
        pessoa.setNome("Ana");
        System.out.println("Nome: " + pessoa.getNome());
    }
}
