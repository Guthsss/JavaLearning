package Composicao;

public class Carro {
    private String modelo;
    private Motor motor; // parte obrigatória

    public Carro(String modelo, int potenciaMotor) {
        this.modelo = modelo;
        this.motor = new Motor(potenciaMotor); // criado dentro: composição
    }

    public void ligar() {
        motor.ligar();
        System.out.println("Carro " + modelo + " está ligado.");
    }
}