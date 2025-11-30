public class OperadoresLogicos {
    public static void main(String[] args) {
        boolean temCarteira = true;
        boolean temDinheiro = false;

        System.out.println(temCarteira && temDinheiro); // AND
        System.out.println(temCarteira || temDinheiro); // OR
        System.out.println(!temCarteira);               // NOT
    }
}