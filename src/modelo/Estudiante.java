/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author chach
 */package modelo;

public class Estudiante {

    private String nombre;
    private int edad;

    private static int totalEstudiantes = 0;

    private static String institucion = "Instituto Superior Tecnologico 17 de Julio";

    public Estudiante() {
    }

    public Estudiante(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
        totalEstudiantes++;
    }

    public void mostrarDatos() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Institucion: " + institucion);
        System.out.println("---------------------------");
    }

    public static void mostrarTotalEstudiantes() {
        System.out.println("Total de estudiantes registrados: " + totalEstudiantes);
    }

    public static int getTotalEstudiantes() {
        return totalEstudiantes;
    }

    public static void cambiarInstitucion(String nuevaInstitucion) {
        institucion = nuevaInstitucion;
    }
}
