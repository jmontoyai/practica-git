/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Jeniffer
 */
public class Main {
    public static void main(String[] args) {
        Estudiante e1 = new Estudiante();
        e1.nombre = "Ana";
        e1.edad = 20;
        e1.carrera = "Software";
        e1.mostrarInformacion();

        Estudiante e2 = new Estudiante();
        e2.nombre = "Luis";
        e2.edad = 22;
        e2.carrera = "Sistemas";
        e2.mostrarInformacion();
        
        
        Estudiante e3 = new Estudiante();
        e3.nombre = "Jeniffer";
        e3.edad = 19;
        e3.carrera = "Tecnologia";
        e3.mostrarInformacion();
    }
}

