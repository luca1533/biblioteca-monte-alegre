
public class Exemplar {

    private int codigo;
    private Livro livro;
    private String status;

    public Exemplar(int codigo, Livro livro) {
        this.codigo = codigo;
        this.livro = livro;
        this.status = "Disponível";
    }

    public int getCodigo() {
        return codigo;
    }

    public Livro getLivro() {
        return livro;
    }

    public String getStatus() {
        return status;
    }

    public void emprestar() {
        if (status.equals("Disponível")) {
            status = "Emprestado";
        } else {
            System.out.println("Este exemplar não está disponível.");
        }
    }

    public void devolver() {
        if (status.equals("Emprestado")) {
            status = "Disponível";
        }
    }

    public void marcarComoPerdido() {
        status = "Perdido";
    }

    public void marcarComoDanificado() {
        status = "Danificado";
    }
}
