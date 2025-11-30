package Interface;

// Carro IMPLEMENTA as duas interfaces: IVeiculo e IAutenticavel
public class Carro implements Veiculo, Autenticavel {
    private String modelo;
    private boolean ligado;

    @Override
    public String getModelo() {
        return modelo;
    }

    @Override
    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    @Override
    public void acelerar() {
        if (ligado) {
            System.out.println(modelo + " está acelerando...");
        } else {
            System.out.println(modelo + " está desligado, não pode acelerar.");
        }
    }

    @Override
    public void frear() {
        System.out.println(modelo + " está freando.");
    }

    @Override
    public void ligar(String chave) {
        if ("1234".equals(chave)) {
            ligado = true;
            System.out.println(modelo + " ligado com sucesso!");
        } else {
            System.out.println("Chave inválida, não ligou.");
        }
    }
}

