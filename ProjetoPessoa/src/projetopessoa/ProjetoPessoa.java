package projetopessoa;

public class ProjetoPessoa {

    public static void main(String[] args) {
        Aluno p1 = new Aluno ("João", 18, "20894878", "Informática");
        
        
        System.out.println("Nome: " + p1.getNome());
        System.out.println("Idade: " + p1.getIdade());
        System.out.println("Matricula: " + p1.getMatricula());
        System.out.println("Curso: " + p1.getCurso());

    }

}
