package Interface;

public class Main {
    public static void main(String[] args) {
        Carro carro = new Carro();
        carro.setModelo("Gol");

        carro.acelerar();            // tenta acelerar desligado
        carro.ligar("0000");   // chave errada
        carro.ligar("1234");   // chave certa
        carro.acelerar();            // agora acelera
        carro.frear();
    }
}

