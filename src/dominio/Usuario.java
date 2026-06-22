package dominio;

public class Usuario extends Pessoa{
    protected String telefone;

    public Usuario(int id, String nome, String telefone) {
        super(id, nome);
        this.telefone = telefone;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    @Override
    public String toString() {
        return "| Id do Usuário: "+id+"\n| Nome do Usuario: "+nome+"\n| Telefone do Usuario: "+telefone;
    }
}
