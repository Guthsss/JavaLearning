public class Break {
    public static void main(String[] args) {
        int i = 0;

        while (i < 5) {
            i++;
            if (i == 3) {
                break; // sai do loop quando i == 3
            }
            System.out.println("Valor: " + i); // vai imprimir 1, 2
        }
    }
}
