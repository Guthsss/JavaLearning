public class SwichArrow {
    public static void main(String[] args) {
        int codigo = 2;
        String status = switch (codigo) {
            case 1 -> "Ativo";
            case 2 -> "Inativo";
            case 3 -> "Pendente";
            default -> "Desconhecido";
        };

        System.out.println("Status: " + status);
    }
}
