package dominio;

public class Livro {
    private int id;
    private String titulo;
    private String autor;
    private CategoriaLivro categoria;
    private boolean disponivel = true;

    public Livro(int id, String titulo, String autor, CategoriaLivro categoria) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.categoria = categoria;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public CategoriaLivro getCategoria() {
        return categoria;
    }

    public void setCategoria(CategoriaLivro categoria) {
        this.categoria = categoria;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }

    @Override
    public String toString() {
        return "| Id do Livro: " + id + "\n| Titulo do Livro: " + titulo + "\n| Livro Autor: " + autor + "\n| Categoria do Livro: "
                + categoria + "\n| Dispoinvel: " + disponivel;
    }
}
