package midesvare;

import java.util.List;

public class midesvare {

    public static void main(String[] args) {

        UsuarioDao dao = new UsuarioDao();

        System.out.println("===== INSERTAR USUARIO =====");
        Usuario u1 = new Usuario("Maria", "maria@gmail.com", "3001234567");
        dao.insertarUsuario(u1);

        System.out.println("===== LISTAR USUARIOS =====");
        List<Usuario> lista = dao.listarUsuarios();
        for (Usuario u : lista) {
            System.out.println(u.getId() + " - " + u.getNombre() + " - " + u.getEmail() + " - " + u.getTelefono());
        }

        System.out.println("===== ACTUALIZAR USUARIO (ID = 1) =====");
        Usuario actualizado = new Usuario(1, "Maria Lopez", "mlopez@gmail.com", "3210001111");
        dao.actualizarUsuario(actualizado);

        System.out.println("===== ELIMINAR USUARIO (ID = 2) =====");
        dao.eliminarUsuario(2);

        System.out.println("===== LISTA FINAL =====");
        lista = dao.listarUsuarios();
        for (Usuario u : lista) {
            System.out.println(u.getId() + " - " + u.getNombre() + " - " + u.getEmail() + " - " + u.getTelefono());
        }

    }
}