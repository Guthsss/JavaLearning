import java.util.Scanner;

public class LoopValidacao {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Validar idade (0-120)
        int idade = -1;
        while (idade < 0 || idade > 120) {
            System.out.print("Digite sua idade (0-120): ");
            idade = sc.nextInt();

            if (idade < 0 || idade > 120) {
                System.out.println("Idade inválida! Tente novamente.");
            }
        }
        System.out.println("Idade válida: " + idade);

        // Validar email simples (tem @)
        String email;
        boolean emailValido = false;
        while (!emailValido) {
            System.out.print("Digite seu email: ");
            email = sc.nextLine();

            if (email.contains("@")) {
                emailValido = true;
                System.out.println("Email válido: " + email);
            } else {
                System.out.println("Email deve conter @. Tente novamente.");
            }
        }

        sc.close();
    }
}
