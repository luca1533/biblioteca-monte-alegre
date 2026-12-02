public class Professor extends Leitor {

    private String disciplina;

    public Professor(String nome, String matricula, String disciplina) {
        super(nome, matricula);
        this.disciplina = disciplina;
    }

    public String getDisciplina() {
        return disciplina;
    }

    @Override
    public int getLimiteEmprestimos() {
        return 5;
    }

    @Override
    public int getPrazoEmprestimo() {
        return 15;
    }
}