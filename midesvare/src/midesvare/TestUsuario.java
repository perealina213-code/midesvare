package midesvare;

public class TestUsuario {

    public static void main(String[] args) {

        UsuarioDao dao = new UsuarioDao();

        Usuario u = new Usuario(0, "Lina", "lina@gmail.com", "3123456789");

        if (dao.insertarUsuario(u)) {
            System.out.println("Usuario insertado correctamente.");
        } else {
            System.out.println("Error al insertar usuario.");
        }
    }
}