public class Primitivo {
    public static void main(String[] args) {
        // byte: inteiro pequeno (-128 a 127), ocupa 1 byte
        byte nivelEnergia = 120;
        System.out.println("byte - Energia: " + nivelEnergia);

        // short: inteiro médio (-32.768 a 32.767), ocupa 2 bytes
        short habitantes = 32000;
        System.out.println("short - Habitantes: " + habitantes);

        // int: inteiro padrão (-2 bilhões a 2 bilhões), ocupa 4 bytes
        int pontos = 150_000;
        System.out.println("int - Pontos: " + pontos);

        // long: inteiro grande, precisa do sufixo L, ocupa 8 bytes
        long distanciaEstrela = 900000000000L;
        System.out.println("long - Distância estrela: " + distanciaEstrela);

        // float: decimal simples, precisa do sufixo f, ocupa 4 bytes
        float temperatura = 36.6f;
        System.out.println("float - Temperatura: " + temperatura);

        // double: decimal mais preciso, ocupa 8 bytes
        double pi = 3.1415926535;
        System.out.println("double - Pi: " + pi);

        // char: um caractere só, entre aspas simples
        char inicial = 'J';
        System.out.println("char - Inicial: " + inicial);

        // boolean: só true ou false
        boolean aprovado = true;
        System.out.println("boolean - Aprovado? " + aprovado);
    }
}
