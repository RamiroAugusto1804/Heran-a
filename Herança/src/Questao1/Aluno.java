public class Aluno extends Pessoa {
    private String matr;
    private String curso;

    public Aluno(String nome, int idade, String sexo, String matr, String curso) {
        super(nome, idade, sexo);
        this.matr = matr;
        this.curso = curso;
    }

    public void cancelarMatr() {
        System.out.println("Matrícula cancelada!");
    }
}
