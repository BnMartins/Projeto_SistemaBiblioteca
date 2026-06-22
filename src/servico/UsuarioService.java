package servico;

import dominio.Usuario;

import java.util.ArrayList;

public class UsuarioService {
    ArrayList<Usuario> usuarios = new ArrayList<>();

    public boolean cadastrarUsuario(Usuario usuario) {
        for (Usuario usuario1 : usuarios) {
            if (usuario.getId() == usuario1.getId()) {
               return false;
            } else if(usuario.getTelefone().equals(usuario1.getTelefone())){
                return false;
            }
        }
        usuarios.add(usuario);
        return true;
    }

    public void listarUsuarios() {
        if (usuarios.isEmpty()) {
            System.out.println("Nenhum Usuario cadastrado");
            return;
        }
        for (Usuario usuario : usuarios) {
            System.out.println(usuario);
            System.out.println("==========================");
        }
    }

    public Usuario buscarUsuarioPorId(int id) {
        for (Usuario usuario : usuarios) {
            if (usuario.getId() == id) {
                return usuario;
            }
        }
        return null;
    }
}
