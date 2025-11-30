package Agregacao;

public class Main {
    public static void main(String[] args) {
        // Alunos existem independente da Turma
        Aluno a1 = new Aluno("João");
        Aluno a2 = new Aluno("Maria");

        Turma t1 = new Turma("INF-101");
        t1.adicionarAluno(a1);
        t1.adicionarAluno(a2);

        t1.listarAlunos();
        // Mesmo se a turma "sumir", os objetos Aluno ainda poderiam ser usados em outra Turma
    }
}
