package projetosistemaescolar;

public class ProjetoSistemaEscolar {

    public static void main(String[] args) {

        Professor professor = new Professor();
        professor.setNome("Carlos Silva");
        professor.setCpf("123.456.789-00");
        professor.setDisciplina("Programação");

        Aluno aluno = new Aluno();
        aluno.setNome("João Pedro");
        aluno.setCpf("987.654.321-00");
        aluno.setMatricula("2025001");

        System.out.println("Professor");
        System.out.println("Nome: " + professor.getNome());
        System.out.println("CPF: " + professor.getCpf());
        System.out.println("Disciplina: " + professor.getDisciplina());

        System.out.println();

        System.out.println("Aluno");
        System.out.println("Nome: " + aluno.getNome());
        System.out.println("CPF: " + aluno.getCpf());
        System.out.println("Matricula: " + aluno.getMatricula());
    }
}