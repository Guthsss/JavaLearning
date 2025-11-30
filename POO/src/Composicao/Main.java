package Composicao;

public class Main {
    public static void main(String[] args) {
        Carro carro = new Carro("Civic", 150);
        carro.ligar();
        // Se o Carro "morre", esse Motor também é perdido (forte dependência)
    }
}