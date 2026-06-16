/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author chach
 */package modelo;

public class Main {

    public static void main(String[] args) {

        System.out.println("Sistema de Registro de Estudiantes");
        System.out.println("-----------------------------------");

        Estudiante.mostrarTotalEstudiantes();

        Estudiante estudiante1 = new Estudiante("Ana", 18);
        Estudiante estudiante2 = new Estudiante("Luis", 20);
        Estudiante estudiante3 = new Estudiante("Maria", 19);

        System.out.println("\nDatos de los estudiantes:");
        estudiante1.mostrarDatos();
        estudiante2.mostrarDatos();
        estudiante3.mostrarDatos();

        Estudiante.mostrarTotalEstudiantes();

        System.out.println("Total final: " + Estudiante.getTotalEstudiantes());
    }
}
