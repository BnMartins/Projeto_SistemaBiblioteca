package servico;

import dominio.Livro;

import java.util.ArrayList;
import java.util.Objects;

public class LivroService {
    ArrayList<Livro> livros = new ArrayList<>();

    public boolean cadastrarLivro(Livro livro){
        for (Livro livro1 : livros) {
            if (Objects.equals(livro1.getTitulo(), livro.getTitulo())){
                System.out.println("Livro já cadastrado!");
                return false;
            }
        }
        livros.add(livro);
        return true;
    }

    public void listarLivros(){
        if (livros.isEmpty()){
            System.out.println("Nenhum livro cadastrado...");
            return;
        }
        for (Livro livro : livros) {
            System.out.println(livro);
            System.out.println("=============================");
        }
    }

    public void listaDisponiveis(){
        for (Livro livro : livros) {
            if (livro.isDisponivel()){
                System.out.println(livro);
            }
        }
        System.out.println("Não há livros cadastrados...");
    }

    public void listaNaoDisponiveis(){
        for (Livro livro : livros) {
            if (!livro.isDisponivel()){
                System.out.println(livro);
            }
        }
    }


    public Livro buscarLivroPorId(int id){
        for (Livro livro : livros) {
            if (id == livro.getId()){
                return livro;
            }
        }
        return null;
    }
}
