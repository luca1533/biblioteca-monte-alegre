public class Livro {

    private String titulo;
    private String autor;
    private String editora;
    private int anoPublicacao;
    private String area;

    public Livro(String titulo, String autor, String editora, int anoPublicacao, String area) {
        this.titulo = titulo;
        this.autor = autor;
        this.editora = editora;
        this.anoPublicacao = anoPublicacao;
        this.area = area;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public String getEditora() {
        return editora;
    }

    public int getAnoPublicacao() {
        return anoPublicacao;
    }

    public String getArea() {
        return area;
    }

    public void exibirDados() {
        System.out.println("Título: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Editora: " + editora);
        System.out.println("Ano de publicação: " + anoPublicacao);
        System.out.println("Área: " + area);
    }
}