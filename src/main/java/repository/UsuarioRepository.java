package repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import db.Conexion;
import model.Usuario;

public class UsuarioRepository {
    /** Insertar usuario */
    public void insertarUsuario(Usuario usuario) {
        String sql = "INSERT INTO usuario (nombre, edad) VALUES (?, ?)";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement preparedStatement = conn.prepareStatement(sql)) {

            preparedStatement.setString(1, usuario.getNombre());
            preparedStatement.setLong(2, usuario.getEdad());

            preparedStatement.executeUpdate();
            System.out.println("Usuario insertado correctamente");

        } catch (Exception e) {
            e.printStackTrace();
        }
        }

    /** Listar usuarios */
    public List<Usuario> listarUsuarios() {
        List<Usuario> usuarios = new ArrayList<>();
        String sql = "SELECT * FROM usuario";

        try (Connection connection = Conexion.getConnection();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {

            while (resultSet.next()) {
                usuarios.add(new Usuario(
                        resultSet.getInt("id"),
                        resultSet.getString("nombre"),
                        resultSet.getLong("edad")));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return usuarios;
    }

    public Usuario consultarUsuario(String nombre) {
        Usuario usuario = null;
        String sql = "SELECT id, nombre, edad FROM usuario WHERE nombre = ?";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement preparedStatement = conn.prepareStatement(sql)) {

            preparedStatement.setString(1, nombre);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    usuario = new Usuario(
                            resultSet.getInt("id"),
                            resultSet.getString("nombre"),
                            resultSet.getLong("edad"));
                }
            }

            } catch (Exception e) {
            e.printStackTrace();
        }

        return usuario;
    }

    public boolean eliminarUsuario(Integer id) {
        String sql = "DELETE FROM usuario WHERE id = ?";
        boolean eliminado = false;

        try (Connection conn = Conexion.getConnection();
             PreparedStatement preparedStatement = conn.prepareStatement(sql)) {

            preparedStatement.setInt(1, id);
            int filas = preparedStatement.executeUpdate();

            if (filas > 0) {
                eliminado = true;
                System.out.println("Usuario eliminado correctamente");
            } else {
                System.out.println("No se encontró usuario con ID: " + id);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return eliminado;
    }
    /**Actualizar Usuario */
public boolean actualizarUsuario(Usuario usuario){
    String sql = "UPDATE usuario SET nombre= ?, edad= ? WHERE id= ?";
    boolean actualizado= false;

    try(Connection conn =Conexion.getConnection();
        PreparedStatement preparedStatement= conn.prepareStatement(sql)){
        preparedStatement.setString(1, usuario.getNombre());
        preparedStatement.setLong(2, usuario.getEdad());
        preparedStatement.setInt(3,usuario.getId());

int filas= preparedStatement.executeUpdate();
if (filas>0) {
    actualizado= true;
    System.out.println("Usuario actualizado correctamente");
}else{
    System.out.println("No se encontro usuario con ID: "+usuario.getId());
}
    }catch (Exception e){
        e.printStackTrace();
    }
    return actualizado;
}
}

