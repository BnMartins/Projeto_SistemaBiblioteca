package Main;

import dominio.CategoriaLivro;
import dominio.Emprestimo;
import dominio.Livro;
import dominio.Usuario;
import servico.EmprestimoService;
import servico.LivroService;
import servico.UsuarioService;

import java.time.LocalDate;
import java.util.InputMismatchException;
import java.util.Scanner;

public class SistemaBibliotecaMain {
    public static void main(String[] args) throws InterruptedException {
        UsuarioService usuarioService = new UsuarioService();
        LivroService livroService = new LivroService();
        EmprestimoService emprestimoService = new EmprestimoService();

        Scanner scanner = new Scanner(System.in);
        CategoriaLivro categoriaLivro = null;
        int proximoIdUsuario = 1;
        int proximoIdLivro = 1;
        int proximoIdEmprestimo = 1;
        int opcao;

        while (true) {
            System.out.println("============= Biblioteca Nacional Bn =============");
            System.out.println("1 - Cadastrar Usuario");
            System.out.println("2 - Cadastrar Livro");
            System.out.println("3 - Criar Emprestimo");
            System.out.println("4 - Livros Emprestados");
            System.out.println("5 - Livros Disponíveis");
            System.out.println("6 - Devolver Livro");
            System.out.println("0 - Sair");
            System.out.println("====================================================");
            try {
                System.out.print("Qual opção deseja realizar? ");
                opcao = scanner.nextInt();
                scanner.nextLine();
            }catch (InputMismatchException e){
                System.out.println("Digite apenas números!!");
                scanner.nextLine();
                continue;
            }
            switch (opcao) {
                case 1:
                    System.out.println("==========================");
                    System.out.println("Abrindo cadastro de Usuário...");
                    Thread.sleep(1000);
                    String nome;
                    do {
                    System.out.print("Digite o Nome do Usuário: ");
                    nome = scanner.nextLine();
                    Thread.sleep(1000);
                        if (nome.isBlank()){
                            System.out.println("Nome não pode ser vazio!");
                            System.out.println("==========================");
                        }
                    } while (nome.isBlank());
                    String telefone;
                    do {
                        System.out.print("Digite o telefone do Novo Usuário: ");
                        telefone = scanner.nextLine();
                        if (telefone.isBlank()) {
                            System.out.println("Telefone não pode ser vazio!");
                            System.out.println("==========================");
                        }
                        if (telefone.length() > 11) {
                            System.out.println("O Telefone do Usuário não poder ter mais de 11 caracteres!!");
                            System.out.println("==========================");
                        }
                        if (telefone.length() < 11) {
                            System.out.println("O Telefone do Usuário não poder ter menos de 11 caracteres!!");
                            System.out.println("==========================");
                        }
                        if (!telefone.matches("\\d+")){
                            System.out.println("Digite somente Números!");
                            System.out.println("==========================");
                        }
                    }while (telefone.isBlank() || telefone.length() != 11 || !telefone.matches("\\d+"));
                    Usuario usuario = new Usuario(proximoIdUsuario, nome, telefone);
                    if (usuarioService.cadastrarUsuario(usuario)){
                        System.out.println("Usuário cadastrado com Sucesso!!");
                        proximoIdUsuario++;
                        Thread.sleep(1500);
                    } else {
                        System.out.println("Usuário já cadastrado...");
                    }
                    break;
                case 2:
                    System.out.println("==========================");
                    System.out.println("Abrindo cadastro de Livros...");
                    Thread.sleep(1000);
                    String titulo;
                    do {
                        System.out.print("Digite o Tiulo do Livro: ");
                        titulo = scanner.nextLine();
                        if (titulo.isBlank()){
                            System.out.println("O nome do Livro não pode estar vazio!");
                            System.out.println("==========================");
                        }
                    } while (titulo.isBlank());
                    String autor;
                    do {
                        System.out.print("Digite o Nome do Autor do Livro " + titulo + ": ");
                        autor = scanner.nextLine();
                        if (autor.isBlank()){
                            System.out.println("Nome do Autor não pode estar vazio!");
                            System.out.println("==========================");
                        }
                    }while (autor.isBlank());
                    System.out.println("Categoria do Livro "+titulo+":");
                    System.out.println("1 - Romance");
                    System.out.println("2 - Ficcção");
                    System.out.println("3 - Terror");
                    System.out.println("4 - Tecnologia");
                    int categoria;
                    try {
                        System.out.print("Selecione a Categoria: ");
                        categoria = scanner.nextInt();
                        scanner.nextLine();
                    }catch (InputMismatchException e) {
                        System.out.println("Digite somente números!");
                        scanner.nextLine();
                        continue;
                    }
                    Thread.sleep(1000);
                    if (categoria == 1){
                        categoriaLivro = CategoriaLivro.ROMANCE;
                    }else if (categoria == 2){
                        categoriaLivro = CategoriaLivro.FICCAO;
                    }else if (categoria == 3){
                        categoriaLivro = CategoriaLivro.TERROR;
                    } else if (categoria == 4) {
                        categoriaLivro = CategoriaLivro.TECNOLOGIA;
                    } else {
                        System.out.println("Categoria Inváilida...");
                        return;
                    }
                    Thread.sleep(1000);
                    Livro livro = new Livro(proximoIdLivro, titulo, autor, categoriaLivro);
                    if (livroService.cadastrarLivro(livro)){
                        System.out.println("Livro cadastrado com sucesso!");
                        proximoIdLivro++;
                    } else {
                        System.out.println("Livro não cadastrado...");
                    }
                    break;
                case 3:
                    System.out.println("==========================");
                    System.out.println("Abrindo cadastro de Emprestimo...");
                    Thread.sleep(1000);
                    usuarioService.listarUsuarios();
                    Thread.sleep(500);
                    int idUsuarioEmprestimo;
                    try {
                        System.out.print("Selecione o id do Usuario quer quer fazer o Emprestimo: ");
                        idUsuarioEmprestimo = scanner.nextInt();
                        scanner.nextLine();
                    }catch (InputMismatchException e){
                        System.out.println("Digite apenas Números");
                        scanner.nextLine();
                        continue;
                    }
                    scanner.nextLine();
                    System.out.println("=============================");
                    Usuario usuarioEmprestimo = usuarioService.buscarUsuarioPorId(idUsuarioEmprestimo);
                    if (usuarioEmprestimo == null){
                        System.out.println("Usuario não encontrado");
                        break;
                    }
                    System.out.println("Abrindo cadastro de Emprestimo...");
                    System.out.println("=============================");
                    Thread.sleep(1000);
                    livroService.listarLivros();
                    System.out.println("=============================");
                    Thread.sleep(500);
                    int idLivroEmprestimo;
                    try {
                        System.out.print("Selecione o id do Livro que o Usuario quer fazer Emprestimo: ");
                        idLivroEmprestimo = scanner.nextInt();
                        scanner.nextLine();
                    }catch (InputMismatchException e){
                        System.out.println("Digite somente números");
                        scanner.nextLine();
                        continue;
                    }
                    Thread.sleep(1500);
                    Livro livroEmprestimo = livroService.buscarLivroPorId(idLivroEmprestimo);
                    if (livroEmprestimo == null){
                        System.out.println("Livro não encontrado");
                        break;
                    }
                    Emprestimo emprestimo = new Emprestimo(proximoIdEmprestimo,usuarioEmprestimo,livroEmprestimo);
                    if (emprestimoService.criarEmprestimo(emprestimo)){
                        Thread.sleep(1000);
                        System.out.println("Empréstimo criado com sucesso!");
                        proximoIdEmprestimo++;
                    } else {
                        Thread.sleep(1000);
                        System.out.println("Empréstimo do livro não foi feito!");
                    }
                    break;
                case 4:
                    System.out.println("=============================");
                    System.out.println("Abrindo lista de Emprestimos...");
                    Thread.sleep(500);
                    emprestimoService.listarEmprestimo();
                    System.out.println("=============================");
                    Thread.sleep(1000);
                    String resposta;
                    do {
                        System.out.print("Deseja verificar se algum desses Emprestimos tem multa a pagar? [Sim/Não] ");
                        resposta = scanner.nextLine();
                        if (resposta.isBlank()){
                            System.out.println("Digite somente [Sim/Não]!");
                            System.out.println("=============================");
                        }
                        if (resposta.matches("\\d+")){
                            System.out.println("Não digite números! Digite apenas [Sim/Não].");
                            System.out.println("=============================");
                        }
                    }while (!resposta.equalsIgnoreCase("sim") && !resposta.equalsIgnoreCase("não") && !resposta.equalsIgnoreCase("nao"));
                    if (resposta.equalsIgnoreCase("sim")){
                        int possivelMulta;
                        try {
                            System.out.print("Digite o Id do Usuário q deseja verificar possivel multa em aberto: ");
                            possivelMulta = scanner.nextInt();
                            scanner.nextLine();
                        }catch (InputMismatchException e){
                            System.out.println("Digite somente números!");
                            scanner.nextLine();
                            continue;
                        }
                        Emprestimo emprestimo1 = emprestimoService.buscarEmprestimoAtivoPorId(possivelMulta);
                        if (emprestimo1 != null){
                            emprestimoService.calcularMultas(emprestimo1);
                        } else {
                            System.out.println("O Usuário " + emprestimo1.getUsuario().getNome() + " não tem multas a pagar");
                        }
                    }else if (resposta.equalsIgnoreCase("não")){
                        System.out.println("Voltando pro Menu...");
                    } else if (resposta.equalsIgnoreCase("nao")) {
                        System.out.println("Voltando pro Menu...");
                    }
                    break;
                case 5:
                    System.out.println("=============================");
                    System.out.println("Abrindo lista de Livros Disponiveis!");
                    Thread.sleep(1000);
                    livroService.listaDisponiveis();
                    Thread.sleep(1000);
                    System.out.println("=============================");
                    break;
                case 6:
                    System.out.println("=============================");
                    System.out.println("Abrindo Página para devolver livro!");
                    Thread.sleep(1000);
                    emprestimoService.listarEmprestimo();
                    int devolverLivro;
                    try {
                        System.out.println("Qual o id do livro deseja devolver? ");
                        devolverLivro = scanner.nextInt();
                        scanner.nextLine();
                    }catch (InputMismatchException e){
                        System.out.println("Digite somente números!");
                        scanner.nextLine();
                        continue;
                    }
                    Emprestimo emprestimo1 = emprestimoService.buscarEmprestimoAtivoPorId(devolverLivro);
                    if (emprestimo1 != null){
                        System.out.println("Deseja devolver esse Livro? [Sim/Não] ");
                        String resposta1 = scanner.nextLine();
                        if (resposta1.equalsIgnoreCase("sim")){
                            emprestimoService.devolverLivro(emprestimo1);
                        }else if (resposta1.equalsIgnoreCase("não")){
                            System.out.println("Operação Cancelada!");
                        }
                    } else {
                        System.out.println("Empréstimo não encontrado!");
                        break;
                    }
                    break;
                case 0:
                    System.out.println("Saindo...");
                    return;
                default:
                    System.out.println("Opção Inválida!");
                    break;
            }
        }
    }
}
