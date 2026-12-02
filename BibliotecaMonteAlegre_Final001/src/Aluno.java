public class Aluno extends Leitor {

    private String turma;
    private String telefoneResponsavel;

    public Aluno(String nome, String matricula, String turma, String telefoneResponsavel) {
        super(nome, matricula);
        this.turma = turma;
        this.telefoneResponsavel = telefoneResponsavel;
    }

    public String getTurma() {
        return turma;
    }

    public String getTelefoneResponsavel() {
        return telefoneResponsavel;
    }

    @Override
    public int getLimiteEmprestimos() {
        return 2;
    }

    @Override
    public int getPrazoEmprestimo() {
        return 7;
    }
}