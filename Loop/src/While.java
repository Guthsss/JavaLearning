import java.util.Scanner;

public class While {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // EXEMPLO 1: repetir mensagem N vezes
        System.out.print("Quantas vezes deseja repetir a mensagem? ");
        int vezes = sc.nextInt();

        int contador = 0;
        while (contador < vezes) {
            System.out.println("Repetição número: " + (contador + 1));
            contador++;
        }

        // EXEMPLO 2: somar números positivos até digitar número negativo
        int soma = 0;
        int numero;

        System.out.println("\nDigite números positivos para somar (negativo encerra):");
        numero = sc.nextInt();

        while (numero >= 0) {
            soma += numero;
            numero = sc.nextInt();
        }

        System.out.println("Soma final = " + soma);

        sc.close();
    }
}


