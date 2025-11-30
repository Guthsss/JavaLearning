package Polimorfismo;

public class Main {
    public static void main(String[] args) {
        Alimento racao = new Alimento("ração");
        Alimento peixe = new Alimento("peixe");

        Animal dog = new Cachorro("Rex", racao);
        Animal cat = new Gato("Mimi", peixe);

        // Polimorfismo: tanto dog quanto cat são Animal
        Animal[] animais = {dog, cat};

        for (Animal a : animais) {
            a.comer();      // usa método da superclasse
            a.fazerSom();   // usa método sobrescrito
            System.out.println();
        }
    }
}
