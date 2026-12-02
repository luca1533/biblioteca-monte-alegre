
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.temporal.ChronoUnit;

public class Biblioteca {

    private List<Livro> livros;
    private List<Exemplar> exemplares;
    private List<Leitor> leitores;
    private List<Emprestimo> emprestimos;
    private Map<Livro, List<Leitor>> listaEspera;

    public Biblioteca() {
        livros = new ArrayList<>();
        exemplares = new ArrayList<>();
        leitores = new ArrayList<>();
        emprestimos = new ArrayList<>();
        listaEspera = new HashMap<>();
    }

    public void cadastrarLivro(Livro livro) {
        livros.add(livro);
        System.out.println("Livro cadastrado com sucesso!");
    }

    public boolean adicionarExemplar(Exemplar exemplar) {

        int quantidade = 0;

        for (Exemplar e : exemplares) {
            if (e.getLivro() == exemplar.getLivro()) {
                quantidade++;
            }

            if (e.getCodigo() == exemplar.getCodigo()) {
                System.out.println("Codigo de exemplar ja utilizado.");
                return false;
            }
        }

        if (quantidade >= 30) {
            System.out.println("Limite de 30 exemplares por titulo atingido.");
            return false;
        }

        exemplares.add(exemplar);
        System.out.println("Exemplar adicionado com sucesso!");
        return true;
    }

    public int proximoCodigoExemplar() {
        int maior = 0;

        for (Exemplar e : exemplares) {
            if (e.getCodigo() > maior) {
                maior = e.getCodigo();
            }
        }

        return maior + 1;
    }

    public void cadastrarLeitor(Leitor leitor) {

        if (buscarLeitor(leitor.getMatricula()) != null) {
            System.out.println("Ja existe um leitor com essa matricula.");
            return;
        }

        leitores.add(leitor);
        System.out.println("Leitor cadastrado com sucesso!");
    }

    public Livro buscarLivro(String titulo) {
        for (Livro livro : livros) {
            if (livro.getTitulo().equalsIgnoreCase(titulo)) {
                return livro;
            }
        }
        return null;
    }

    public Leitor buscarLeitor(String matricula) {
        for (Leitor leitor : leitores) {
            if (leitor.getMatricula().equalsIgnoreCase(matricula)) {
                return leitor;
            }
        }
        return null;
    }

    public Emprestimo buscarEmprestimoAtivo(Leitor leitor, Livro livro) {
        for (Emprestimo emprestimo : emprestimos) {
            if (emprestimo.getLeitor() == leitor &&
                emprestimo.getExemplar().getLivro() == livro &&
                !emprestimo.isDevolvido()) {
                return emprestimo;
            }
        }
        return null;
    }

    public void consultarAcervo() {
        System.out.println("\n===== ACERVO DA BIBLIOTECA =====");

        for (Livro livro : livros) {
            livro.exibirDados();

            for (Exemplar exemplar : exemplares) {
                if (exemplar.getLivro() == livro) {
                    System.out.println("Exemplar: " + exemplar.getCodigo());
                    System.out.println("Status: " + exemplar.getStatus());
                }
            }

            System.out.println("-----------------------------");
        }
    }

    public void emprestar(Leitor leitor, Livro livro) {

        int ativos = 0;

        for (Emprestimo emprestimo : emprestimos) {
            if (emprestimo.getLeitor() == leitor &&
                !emprestimo.isDevolvido()) {

                ativos++;

                if (emprestimo.estaAtrasado()) {
                    System.out.println("Leitor possui emprestimo atrasado.");
                    return;
                }
            }
        }

        if (ativos >= leitor.getLimiteEmprestimos()) {
            System.out.println("Limite de emprestimos atingido.");
            return;
        }

        List<Leitor> fila = listaEspera.get(livro);

        if (fila != null && !fila.isEmpty() &&
            fila.get(0) != leitor) {

            adicionarListaEspera(livro, leitor);
            System.out.println("Existe leitor na frente na lista de espera.");
            return;
        }

        for (Exemplar exemplar : exemplares) {

            if (exemplar.getLivro() == livro &&
                exemplar.getStatus().equals("Disponível")) {

                exemplar.emprestar();

                Emprestimo novo = new Emprestimo(leitor, exemplar);
                emprestimos.add(novo);

                if (fila != null && !fila.isEmpty() &&
                    fila.get(0) == leitor) {

                    fila.remove(0);

                    if (fila.isEmpty()) {
                        listaEspera.remove(livro);
                    }
                }

                System.out.println("Emprestimo realizado com sucesso!");
                System.out.println("Data de devolucao: " +
                    novo.getDataDevolucao());
                return;
            }
        }

        adicionarListaEspera(livro, leitor);
        System.out.println("Nao ha exemplares disponiveis.");
        System.out.println("Leitor adicionado a lista de espera.");
    }

    public void adicionarListaEspera(Livro livro, Leitor leitor) {

        listaEspera.putIfAbsent(livro, new ArrayList<>());

        List<Leitor> fila = listaEspera.get(livro);

        if (!fila.contains(leitor)) {
            fila.add(leitor);
        }
    }

    public void devolver(Emprestimo emprestimo) {

        if (emprestimo != null &&
            emprestimos.contains(emprestimo) &&
            !emprestimo.isDevolvido()) {

            emprestimo.devolver();

            List<Leitor> fila =
                listaEspera.get(emprestimo.getExemplar().getLivro());

            if (fila != null && !fila.isEmpty()) {
                System.out.println("Proximo leitor na lista de espera: " +
                    fila.get(0).getNome());
            }

        } else {
            System.out.println("Emprestimo nao encontrado ou ja devolvido.");
        }
    }

    public void renovar(Emprestimo emprestimo) {

        if (emprestimo == null || emprestimo.isDevolvido()) {
            System.out.println("Emprestimo nao encontrado ou ja devolvido.");
            return;
        }

        Livro livro = emprestimo.getExemplar().getLivro();
        List<Leitor> fila = listaEspera.get(livro);

        if (fila != null && !fila.isEmpty()) {
            System.out.println("Nao e possivel renovar.");
            System.out.println("Existe leitor aguardando este livro.");
            return;
        }

        emprestimo.renovar();
    }

    public void marcarExemplarComoPerdido(int codigo) {

        for (Exemplar exemplar : exemplares) {
            if (exemplar.getCodigo() == codigo) {

                if (!exemplar.getStatus().equals("Disponível")) {
                    System.out.println("Exemplar nao esta disponivel para alteracao.");
                    return;
                }

                exemplar.marcarComoPerdido();
                System.out.println("Exemplar marcado como perdido.");
                return;
            }
        }

        System.out.println("Exemplar nao encontrado.");
    }

    public void marcarExemplarComoDanificado(int codigo) {

        for (Exemplar exemplar : exemplares) {
            if (exemplar.getCodigo() == codigo) {

                if (!exemplar.getStatus().equals("Disponível")) {
                    System.out.println("Exemplar nao esta disponivel para alteracao.");
                    return;
                }

                exemplar.marcarComoDanificado();
                System.out.println("Exemplar marcado como danificado.");
                return;
            }
        }

        System.out.println("Exemplar nao encontrado.");
    }

    public void consultarEmprestimos() {

        System.out.println("\n===== EMPRESTIMOS =====");

        for (Emprestimo emprestimo : emprestimos) {

            System.out.println("Leitor: " +
                emprestimo.getLeitor().getNome());

            System.out.println("Livro: " +
                emprestimo.getExemplar().getLivro().getTitulo());

            System.out.println("Data de devolucao: " +
                emprestimo.getDataDevolucao());

            System.out.println("Atrasado: " +
                (emprestimo.estaAtrasado() ? "Sim" : "Nao"));

            System.out.println("-----------------------------");
        }
    }

    public void consultarAtrasos() {

        System.out.println("\n===== LEITORES COM ATRASO =====");

        boolean encontrou = false;

        for (Emprestimo emprestimo : emprestimos) {

            if (!emprestimo.isDevolvido() &&
                emprestimo.estaAtrasado()) {

                long dias = ChronoUnit.DAYS.between(
                    emprestimo.getDataDevolucao(), LocalDate.now());

                System.out.println("Leitor: " +
                    emprestimo.getLeitor().getNome());

                System.out.println("Livro: " +
                    emprestimo.getExemplar().getLivro().getTitulo());

                System.out.println("Dias de atraso: " + dias);
                System.out.println("-----------------------------");

                encontrou = true;
            }
        }

        if (!encontrou) {
            System.out.println("Nenhum emprestimo atrasado.");
        }
    }

    public void relatorioLivrosMaisEmprestados() {

        System.out.println("\n===== LIVROS MAIS EMPRESTADOS NO MES =====");

        Map<String, Integer> quantidade = new HashMap<>();

        YearMonth mesAtual = YearMonth.now();

        for (Emprestimo emprestimo : emprestimos) {

            YearMonth mesEmprestimo =
                YearMonth.from(emprestimo.getDataEmprestimo());

            if (mesEmprestimo.equals(mesAtual)) {

                String titulo =
                    emprestimo.getExemplar().getLivro().getTitulo();

                quantidade.put(titulo,
                    quantidade.getOrDefault(titulo, 0) + 1);
            }
        }

        if (quantidade.isEmpty()) {
            System.out.println("Nenhum emprestimo registrado neste mes.");
            return;
        }

        for (String titulo : quantidade.keySet()) {
            System.out.println(titulo + ": " +
                quantidade.get(titulo) + " emprestimo(s)");
        }
    }
}
