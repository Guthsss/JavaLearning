package Polimorfismo;

// Classe auxiliar (composição): todo Animal tem um Alimento
public class Alimento {
    private String tipo;

    public Alimento(String tipo) {
        this.tipo = tipo;
    }

    public String getTipo() {
        return tipo;
    }
}

