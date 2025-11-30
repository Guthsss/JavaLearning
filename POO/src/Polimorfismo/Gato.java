package Polimorfismo;

// Gato é outro tipo de Animal
public class Gato extends Animal {
    public Gato(String nome, Alimento alimento) {
        super(nome, alimento);
    }

    @Override
    public void fazerSom() {
        System.out.println(getNome() + " diz: miau!");
    }
}
