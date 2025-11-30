package Polimorfismo;

// Cachorro é um tipo de Animal
public class Cachorro extends Animal {
    public Cachorro(String nome, Alimento alimento) {
        super(nome, alimento);
    }

    @Override
    public void fazerSom() {
        System.out.println(getNome() + " diz: au au!");
    }
}
