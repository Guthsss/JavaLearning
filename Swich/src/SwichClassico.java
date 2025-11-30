public class SwichClassico {
    public static void main(String[] args) {
        int dia = 3;
        String nomeDia;

        switch (dia) {
            case 1:
                nomeDia = "Domingo";
                break;
            case 2:
                nomeDia = "Segunda";
                break;
            case 3:
                nomeDia = "Terça";
                break;
            default:
                nomeDia = "Outro";
        }

        System.out.println("Dia escolhido: " + nomeDia);
    }
}
