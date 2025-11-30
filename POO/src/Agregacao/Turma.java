package Agregacao;

import java.util.ArrayList;
import java.util.List;

// Agregação: Turma TEM VÁRIOS Alunos, mas não "dona" deles
public class Turma {
    private String codigo;
    private List<Aluno> alunos; // recebe alunos de fora

    public Turma(String codigo) {
        this.codigo = codigo;
        this.alunos = new ArrayList<>();
    }

    public void adicionarAluno(Aluno aluno) {
        alunos.add(aluno); // só usa a referência, não cria o aluno
    }

    public void listarAlunos() {
        System.out.println("Turma " + codigo + ":");
        for (Aluno a : alunos) {
            System.out.println("- " + a.getNome());
        }
    }
}
