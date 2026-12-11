package com.smartmeal.main;

import com.smartmeal.dao.UsuarioDAO;
import com.smartmeal.model.Usuario;

import java.time.LocalDate;
import java.util.List;

/**
 * Clase principal ejecutable para verificar la conexion JDBC con MySQL
 * y demostrar las operaciones CRUD (Insercion, Consulta, Actualizacion y Eliminacion)
 * del modulo de Usuarios en Smart Meal.
 *
 * @author Pedro Pablo Rivas Arboleda
 * @version 1.0
 */
public class MainApp {

    public static void main(String[] args) {
        UsuarioDAO usuarioDAO = new UsuarioDAO();

        System.out.println("==========================================================");
        System.out.println("   SMART MEAL - MODULO DE GESTION DE USUARIOS (JDBC)      ");
        System.out.println("==========================================================");

        // 1. INSERCION (CREATE)
        System.out.println("\n--- 1. INSERCION DE USUARIO (CREATE) ---");
        Usuario nuevoUsuario = new Usuario(
                "Laura Camila Gomez",
                "laura.gomez@smartmeal.co",
                "$2b$12$HashSeguroEjemplo2026",
                LocalDate.of(2001, 8, 22),
                64.5,
                168,
                "Perdida de peso"
        );

        if (usuarioDAO.insertarUsuario(nuevoUsuario)) {
            System.out.println("[OK] Usuario registrado con exito -> " + nuevoUsuario);
        } else {
            System.out.println("[ERROR] No se pudo registrar el usuario.");
        }

        // 2. CONSULTA GENERAL (READ)
        System.out.println("\n--- 2. CONSULTA DE USUARIOS (READ) ---");
        List<Usuario> usuarios = usuarioDAO.listarUsuarios();
        for (Usuario u : usuarios) {
            System.out.println(" -> " + u);
        }

        // 3. ACTUALIZACION (UPDATE)
        int idPrueba = nuevoUsuario.getIdUsuario();
        if (idPrueba > 0) {
            System.out.println("\n--- 3. ACTUALIZACION DE USUARIO (UPDATE) ---");
            if (usuarioDAO.actualizarUsuario(idPrueba, 62.0, "Mantenimiento")) {
                System.out.println("[OK] Usuario ID " + idPrueba + " actualizado correctamente.");
                Usuario actualizado = usuarioDAO.buscarUsuarioPorId(idPrueba);
                System.out.println(" -> Registro actualizado: " + actualizado);
            }

            // 4. ELIMINACION (DELETE)
            System.out.println("\n--- 4. ELIMINACION DE USUARIO (DELETE) ---");
            if (usuarioDAO.eliminarUsuario(idPrueba)) {
                System.out.println("[OK] Usuario ID " + idPrueba + " eliminado correctamente.");
            }
        }

        System.out.println("\n==========================================================");
        System.out.println("   FIN DE LA EJECUCION DE PRUEBAS CRUD JDBC               ");
        System.out.println("==========================================================");
    }
}
