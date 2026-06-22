package servico;

import dominio.Emprestimo;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;

public class EmprestimoService {
    ArrayList<Emprestimo> emprestimos = new ArrayList<>();


    public boolean criarEmprestimo(Emprestimo emprestimo) {
        if (!emprestimo.getLivro().isDisponivel()) {
            System.out.println("Emprestimo do livro " + emprestimo.getLivro().getTitulo() + " já emprestado...");
            return false;
        }
        emprestimo.setDataEmprestimo(LocalDate.now());
        emprestimo.getLivro().setDisponivel(false);
        emprestimos.add(emprestimo);
        return true;
    }

    public void devolverLivro(Emprestimo emprestimo) {
        if (emprestimo.getLivro().isDisponivel()) {
            System.out.println("Livro "+emprestimo.getLivro().getTitulo()+" já disponível na biblioteca.");
            return;
        }
        emprestimo.getLivro().setDisponivel(true);
        emprestimo.setDevolvido(true);
        emprestimo.setDataDevolucao(LocalDate.now());
        System.out.println("Livro Devolvido com sucesso!");
    }

    public void listarEmprestimo() {
        if (emprestimos.isEmpty()) {
            System.out.println("Lista de Emprestimos Vazia...");
            return;
        }
        for (Emprestimo emprestimo : emprestimos) {
            System.out.println(emprestimo);
            System.out.println("=============================");
        }
    }


    public Emprestimo emprestimoBuscarPorId(int id){
        for (Emprestimo emprestimo : emprestimos) {
            if (id == emprestimo.getId()){
                return emprestimo;
            }
        }
        return null;
    }

    public Emprestimo buscarEmprestimoAtivoPorId(int id){
        for (Emprestimo emprestimo : emprestimos) {
            if (id == emprestimo.getId() && !emprestimo.isDevolvido()){
                return emprestimo;
            }
        }
        return null;
    }

    public double calcularMultas(Emprestimo emprestimo) {
        double multa;
        LocalDate dataEmprestado = emprestimo.getDataEmprestimo();
        LocalDate hoje = LocalDate.now();
        long diasDecorridos;
        if (emprestimo.isDevolvido()){
            diasDecorridos = ChronoUnit.DAYS.between(dataEmprestado, emprestimo.getDataDevolucao());
            if (diasDecorridos > 7){
            double diasAtraso = diasDecorridos - 7;
            multa = diasAtraso * 2.0;
            System.out.println("Dias de Atraso: "+diasAtraso);
            return multa;
            }
        } else {
            diasDecorridos = ChronoUnit.DAYS.between(dataEmprestado, hoje);
            if (diasDecorridos > 7){
                double diasAtraso = diasDecorridos - 7;
                multa = diasAtraso * 2.0;
                System.out.println("Dias de Atraso: "+diasAtraso);
                return multa;
            }
        }
        return 0;
    }
}
