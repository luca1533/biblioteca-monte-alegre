
import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);
        Biblioteca biblioteca = new Biblioteca();

        // Livros iniciais do acervo
        Livro livro1 = new Livro("Dom Casmurro", "Machado de Assis",
                "Principis", 1899, "Literatura");
        Livro livro2 = new Livro("O Cortico", "Aluisio Azevedo",
                "Martin Claret", 1890, "Literatura");
        Livro livro3 = new Livro("A Hora da Estrela", "Clarice Lispector",
                "Rocco", 1977, "Literatura");

        biblioteca.cadastrarLivro(livro1);
        biblioteca.adicionarExemplar(new Exemplar(biblioteca.proximoCodigoExemplar(), livro1));
        biblioteca.adicionarExemplar(new Exemplar(biblioteca.proximoCodigoExemplar(), livro1));

        biblioteca.cadastrarLivro(livro2);
        biblioteca.adicionarExemplar(new Exemplar(biblioteca.proximoCodigoExemplar(), livro2));
        biblioteca.adicionarExemplar(new Exemplar(biblioteca.proximoCodigoExemplar(), livro2));

        biblioteca.cadastrarLivro(livro3);
        biblioteca.adicionarExemplar(new Exemplar(biblioteca.proximoCodigoExemplar(), livro3));
        biblioteca.adicionarExemplar(new Exemplar(biblioteca.proximoCodigoExemplar(), livro3));

        int opcao;

        do {
            System.out.println("\n======================================");
            System.out.println("   BIBLIOTECA ESCOLAR MONTE ALEGRE");
            System.out.println("======================================");
            System.out.println("1 - Cadastrar livro");
            System.out.println("2 - Cadastrar aluno");
            System.out.println("3 - Cadastrar professor");
            System.out.println("4 - Realizar emprestimo");
            System.out.println("5 - Registrar devolucao");
            System.out.println("6 - Consultar acervo");
            System.out.println("7 - Consultar emprestimos");
            System.out.println("8 - Consultar atrasos");
            System.out.println("9 - Renovar emprestimo");
            System.out.println("10 - Relatorio mensal de livros mais emprestados");
            System.out.println("11 - Marcar exemplar como perdido");
            System.out.println("12 - Marcar exemplar como danificado");
            System.out.println("0 - Sair");
            System.out.println("--------------------------------------");
            System.out.print("Escolha uma opcao: ");

            opcao = Integer.parseInt(entrada.nextLine());

            switch (opcao) {

                case 1:
                    System.out.print("Titulo do livro: ");
                    String titulo = entrada.nextLine();

                    System.out.print("Autor: ");
                    String autor = entrada.nextLine();

                    System.out.print("Editora: ");
                    String editora = entrada.nextLine();

                    System.out.print("Ano de publicacao: ");
                    int ano = Integer.parseInt(entrada.nextLine());

                    System.out.print("Area: ");
                    String area = entrada.nextLine();

                    System.out.print("Quantidade de exemplares: ");
                    int quantidade = Integer.parseInt(entrada.nextLine());

                    if (quantidade <= 0) {
                        System.out.println("Informe uma quantidade maior que zero.");
                        break;
                    }

                    Livro novoLivro = new Livro(titulo, autor,
                            editora, ano, area);

                    biblioteca.cadastrarLivro(novoLivro);

                    for (int i = 1; i <= quantidade; i++) {
                        Exemplar exemplar = new Exemplar(
                                biblioteca.proximoCodigoExemplar(), novoLivro);

                        if (!biblioteca.adicionarExemplar(exemplar)) {
                            break;
                        }
                    }
                    break;

                case 2:
                    System.out.print("Nome do aluno: ");
                    String nomeAluno = entrada.nextLine();

                    System.out.print("Matricula: ");
                    String matriculaAluno = entrada.nextLine();

                    System.out.print("Turma: ");
                    String turma = entrada.nextLine();

                    System.out.print("Telefone do responsavel: ");
                    String telefone = entrada.nextLine();

                    Aluno aluno = new Aluno(nomeAluno, matriculaAluno,
                            turma, telefone);

                    biblioteca.cadastrarLeitor(aluno);
                    break;

                case 3:
                    System.out.print("Nome do professor: ");
                    String nomeProfessor = entrada.nextLine();

                    System.out.print("Matricula: ");
                    String matriculaProfessor = entrada.nextLine();

                    System.out.print("Disciplina: ");
                    String disciplina = entrada.nextLine();

                    Professor professor = new Professor(nomeProfessor,
                            matriculaProfessor, disciplina);

                    biblioteca.cadastrarLeitor(professor);
                    break;

                case 4:
                    System.out.print("Matricula do leitor: ");
                    String matriculaEmprestimo = entrada.nextLine();

                    Leitor leitor = biblioteca.buscarLeitor(
                            matriculaEmprestimo);

                    System.out.print("Titulo do livro: ");
                    String tituloEmprestimo = entrada.nextLine();

                    Livro livroEmprestimo = biblioteca.buscarLivro(
                            tituloEmprestimo);

                    if (leitor != null && livroEmprestimo != null) {
                        biblioteca.emprestar(leitor, livroEmprestimo);
                    } else {
                        System.out.println("Leitor ou livro nao encontrado.");
                    }
                    break;

                case 5:
                    System.out.print("Matricula do leitor: ");
                    String matriculaDevolucao = entrada.nextLine();

                    Leitor leitorDevolucao = biblioteca.buscarLeitor(
                            matriculaDevolucao);

                    System.out.print("Titulo do livro: ");
                    String tituloDevolucao = entrada.nextLine();

                    Livro livroDevolucao = biblioteca.buscarLivro(
                            tituloDevolucao);

                    if (leitorDevolucao != null && livroDevolucao != null) {
                        Emprestimo emprestimo = biblioteca.buscarEmprestimoAtivo(
                                leitorDevolucao, livroDevolucao);

                        biblioteca.devolver(emprestimo);
                    } else {
                        System.out.println("Leitor ou livro nao encontrado.");
                    }
                    break;

                case 6:
                    biblioteca.consultarAcervo();
                    break;

                case 7:
                    biblioteca.consultarEmprestimos();
                    break;

                case 8:
                    biblioteca.consultarAtrasos();
                    break;

                case 9:
                    System.out.print("Matricula do leitor: ");
                    String matriculaRenovacao = entrada.nextLine();

                    Leitor leitorRenovacao = biblioteca.buscarLeitor(
                            matriculaRenovacao);

                    System.out.print("Titulo do livro: ");
                    String tituloRenovacao = entrada.nextLine();

                    Livro livroRenovacao = biblioteca.buscarLivro(
                            tituloRenovacao);

                    if (leitorRenovacao != null && livroRenovacao != null) {
                        Emprestimo emprestimo = biblioteca.buscarEmprestimoAtivo(
                                leitorRenovacao, livroRenovacao);

                        biblioteca.renovar(emprestimo);
                    } else {
                        System.out.println("Leitor ou livro nao encontrado.");
                    }
                    break;

                case 10:
                    biblioteca.relatorioLivrosMaisEmprestados();
                    break;

                case 11:
                    System.out.print("Codigo do exemplar perdido: ");
                    int codigoPerdido = Integer.parseInt(entrada.nextLine());
                    biblioteca.marcarExemplarComoPerdido(codigoPerdido);
                    break;

                case 12:
                    System.out.print("Codigo do exemplar danificado: ");
                    int codigoDanificado = Integer.parseInt(entrada.nextLine());
                    biblioteca.marcarExemplarComoDanificado(codigoDanificado);
                    break;

                case 0:
                    System.out.println("Sistema encerrado. Ate logo!");
                    break;

                default:
                    System.out.println("Opcao invalida. Tente novamente.");
            }

        } while (opcao != 0);

        entrada.close();
    }
}
