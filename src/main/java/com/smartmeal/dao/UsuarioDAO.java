package com.smartmeal.dao;

import com.smartmeal.config.ConexionBD;
import com.smartmeal.model.Usuario;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 * Objeto de Acceso a Datos (DAO) para ejecutar operaciones CRUD
 * (Create, Read, Update, Delete) sobre la tabla USUARIO mediante JDBC.
 *
 * @author Pedro Pablo Rivas Arboleda
 * @version 1.0
 */
public class UsuarioDAO {

    /**
     * Inserta un nuevo registro en la tabla USUARIO y asigna el ID generado.
     *
     * @param usuario Objeto {@link Usuario} con los datos a registrar.
     * @return {@code true} si el registro fue insertado correctamente; {@code false} en caso contrario.
     */
    public boolean insertarUsuario(Usuario usuario) {
        String sql = "INSERT INTO USUARIO (nombre, email, contrasena, fecha_nacimiento, peso_kg, altura_cm, objetivo) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, usuario.getNombre());
            ps.setString(2, usuario.getEmail());
            ps.setString(3, usuario.getContrasena());
            ps.setDate(4, Date.valueOf(usuario.getFechaNacimiento()));
            ps.setDouble(5, usuario.getPesoKg());
            ps.setInt(6, usuario.getAlturaCm());
            ps.setString(7, usuario.getObjetivo());

            int filasAfectadas = ps.executeUpdate();
            if (filasAfectadas > 0) {
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) {
                        usuario.setIdUsuario(rs.getInt(1));
                    }
                }
                return true;
            }
        } catch (SQLException e) {
            System.err.println("Error al insertar usuario: " + e.getMessage());
        }
        return false;
    }

    /**
     * Consulta y retorna todos los usuarios registrados en la base de datos.
     *
     * @return Lista de objetos {@link Usuario}.
     */
    public List<Usuario> listarUsuarios() {
        List<Usuario> listaUsuarios = new ArrayList<>();
        String sql = "SELECT id_usuario, nombre, email, contrasena, fecha_nacimiento, peso_kg, altura_cm, objetivo FROM USUARIO";

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Usuario u = new Usuario(
                        rs.getInt("id_usuario"),
                        rs.getString("nombre"),
                        rs.getString("email"),
                        rs.getString("contrasena"),
                        rs.getDate("fecha_nacimiento").toLocalDate(),
                        rs.getDouble("peso_kg"),
                        rs.getInt("altura_cm"),
                        rs.getString("objetivo")
                );
                listaUsuarios.add(u);
            }
        } catch (SQLException e) {
            System.err.println("Error al consultar usuarios: " + e.getMessage());
        }
        return listaUsuarios;
    }

    /**
     * Busca un usuario especifico por su identificador unico.
     *
     * @param idUsuario Identificador primario del usuario.
     * @return Objeto {@link Usuario} si existe, o {@code null} si no se encuentra.
     */
    public Usuario buscarUsuarioPorId(int idUsuario) {
        String sql = "SELECT id_usuario, nombre, email, contrasena, fecha_nacimiento, peso_kg, altura_cm, objetivo "
                   + "FROM USUARIO WHERE id_usuario = ?";

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idUsuario);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Usuario(
                            rs.getInt("id_usuario"),
                            rs.getString("nombre"),
                            rs.getString("email"),
                            rs.getString("contrasena"),
                            rs.getDate("fecha_nacimiento").toLocalDate(),
                            rs.getDouble("peso_kg"),
                            rs.getInt("altura_cm"),
                            rs.getString("objetivo")
                    );
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al buscar usuario por ID: " + e.getMessage());
        }
        return null;
    }

    /**
     * Actualiza el peso corporal y el objetivo nutricional de un usuario existente.
     *
     * @param idUsuario     Identificador del usuario a actualizar.
     * @param nuevoPesoKg   Nuevo peso en kilogramos.
     * @param nuevoObjetivo Nuevo objetivo fisico/nutricional.
     * @return {@code true} si se actualizo al menos un registro.
     */
    public boolean actualizarUsuario(int idUsuario, double nuevoPesoKg, String nuevoObjetivo) {
        String sql = "UPDATE USUARIO SET peso_kg = ?, objetivo = ? WHERE id_usuario = ?";

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setDouble(1, nuevoPesoKg);
            ps.setString(2, nuevoObjetivo);
            ps.setInt(3, idUsuario);

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al actualizar usuario: " + e.getMessage());
        }
        return false;
    }

    /**
     * Elimina un usuario de la base de datos por su ID.
     *
     * @param idUsuario Identificador del usuario a eliminar.
     * @return {@code true} si el registro fue eliminado correctamente.
     */
    public boolean eliminarUsuario(int idUsuario) {
        String sql = "DELETE FROM USUARIO WHERE id_usuario = ?";

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idUsuario);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al eliminar usuario: " + e.getMessage());
        }
        return false;
    }
}
