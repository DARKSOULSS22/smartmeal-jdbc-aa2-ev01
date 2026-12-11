package com.smartmeal.model;

import java.time.LocalDate;

/**
 * Clase modelo (Entidad) que representa un usuario dentro del sistema Smart Meal.
 * Mapea directamente los campos de la tabla USUARIO en MySQL.
 *
 * @author Pedro Pablo Rivas Arboleda
 * @version 1.0
 */
public class Usuario {

    private int idUsuario;
    private String nombre;
    private String email;
    private String contrasena;
    private LocalDate fechaNacimiento;
    private double pesoKg;
    private int alturaCm;
    private String objetivo;

    public Usuario() {
    }

    public Usuario(String nombre, String email, String contrasena, LocalDate fechaNacimiento,
                   double pesoKg, int alturaCm, String objetivo) {
        this.nombre = nombre;
        this.email = email;
        this.contrasena = contrasena;
        this.fechaNacimiento = fechaNacimiento;
        this.pesoKg = pesoKg;
        this.alturaCm = alturaCm;
        this.objetivo = objetivo;
    }

    public Usuario(int idUsuario, String nombre, String email, String contrasena, LocalDate fechaNacimiento,
                   double pesoKg, int alturaCm, String objetivo) {
        this(nombre, email, contrasena, fechaNacimiento, pesoKg, alturaCm, objetivo);
        this.idUsuario = idUsuario;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public double getPesoKg() {
        return pesoKg;
    }

    public void setPesoKg(double pesoKg) {
        this.pesoKg = pesoKg;
    }

    public int getAlturaCm() {
        return alturaCm;
    }

    public void setAlturaCm(int alturaCm) {
        this.alturaCm = alturaCm;
    }

    public String getObjetivo() {
        return objetivo;
    }

    public void setObjetivo(String objetivo) {
        this.objetivo = objetivo;
    }

    @Override
    public String toString() {
        return String.format(
                "Usuario [ID=%d, Nombre=%s, Email=%s, FechaNac=%s, Peso=%.1f kg, Altura=%d cm, Objetivo=%s]",
                idUsuario, nombre, email, fechaNacimiento, pesoKg, alturaCm, objetivo
        );
    }
}
