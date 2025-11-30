package Polimorfismo;

// Classe base abstrata (não pode ser instanciada)
public abstract class Animal {
    private String nome;
    private Alimento alimento; // composição

    public Animal(String nome, Alimento alimento) {
        this.nome = nome;
        this.alimento = alimento;
    }

    public String getNome() {
        return nome;
    }

    public Alimento getAlimento() {
        return alimento;
    }

    // Método polimórfico: cada animal faz um barulho diferente
    public abstract void fazerSom();

    // Método comum
    public void comer() {
        System.out.println(nome + " come " + alimento.getTipo());
    }
}