package Heranca;

public class Animal {
    private String nome;

    public void comer() {
        System.out.println(nome + " está comendo...");
    }

    // getter e setter para acessar o atributo privado
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
}
