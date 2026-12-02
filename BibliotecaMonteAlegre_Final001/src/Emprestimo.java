
import java.time.LocalDate;

public class Emprestimo {

    private Leitor leitor;
    private Exemplar exemplar;
    private LocalDate dataEmprestimo;
    private LocalDate dataDevolucao;
    private boolean renovado;
    private boolean devolvido;

    public Emprestimo(Leitor leitor, Exemplar exemplar) {
        this.leitor = leitor;
        this.exemplar = exemplar;
        this.dataEmprestimo = LocalDate.now();
        this.dataDevolucao = dataEmprestimo.plusDays(
            leitor.getPrazoEmprestimo());
        this.renovado = false;
        this.devolvido = false;
    }

    public Leitor getLeitor() {
        return leitor;
    }

    public Exemplar getExemplar() {
        return exemplar;
    }

    public LocalDate getDataEmprestimo() {
        return dataEmprestimo;
    }

    public LocalDate getDataDevolucao() {
        return dataDevolucao;
    }

    public boolean isDevolvido() {
        return devolvido;
    }

    public boolean isRenovado() {
        return renovado;
    }

    public void renovar() {
        if (devolvido) {
            System.out.println("Este empréstimo já foi devolvido.");
        } else if (renovado) {
            System.out.println("Este empréstimo já foi renovado.");
        } else {
            dataDevolucao = dataDevolucao.plusDays(7);
            renovado = true;
            System.out.println("Empréstimo renovado por mais 7 dias.");
        }
    }

    public void devolver() {
        if (!devolvido) {
            devolvido = true;
            exemplar.devolver();
            System.out.println("Livro devolvido com sucesso!");
        }
    }

    public boolean estaAtrasado() {
        return !devolvido && LocalDate.now().isAfter(dataDevolucao);
    }
}
