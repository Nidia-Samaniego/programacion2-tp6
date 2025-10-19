/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.arraylist3;

/**
 *
 * @author nidia
 */
public class ArrayList3 {

    public static void main(String[] args) {
        
        Universidad universidad = new Universidad("Universidad Nacional");

        // 1. Crear profesores
        Profesor prof1 = new Profesor("P001", "Ana Martínez", "Matemáticas");
        Profesor prof2 = new Profesor("P002", "Luis Gómez", "Física");
        Profesor prof3 = new Profesor("P003", "María Fernández", "Literatura");

        // 1. Crear cursos
        Curso curso1 = new Curso("C001", "Cálculo I");
        Curso curso2 = new Curso("C002", "Física General");
        Curso curso3 = new Curso("C003", "Literatura Española");
        Curso curso4 = new Curso("C004", "Álgebra Lineal");
        Curso curso5 = new Curso("C005", "Física Cuántica");
        
        // 2. Agregar profesores y cursos a la universidad
        universidad.agregarProfesor(prof1);
        universidad.agregarProfesor(prof2);
        universidad.agregarProfesor(prof3);

        universidad.agregarCurso(curso1);
        universidad.agregarCurso(curso2);
        universidad.agregarCurso(curso3);
        universidad.agregarCurso(curso4);
        universidad.agregarCurso(curso5);
        
         // 3. Asignar profesores a cursos
        universidad.asignarProfesorACurso("C001", "P001");
        universidad.asignarProfesorACurso("C004", "P001");
        universidad.asignarProfesorACurso("C002", "P002");
        universidad.asignarProfesorACurso("C005", "P002");
        universidad.asignarProfesorACurso("C003", "P003");
        
        // 4. Listar cursos con su profesor y profesores con sus cursos
        System.out.println("=== Cursos con su profesor ===");
        universidad.listarCursos();
        
        System.out.println("\n=== Profesores con sus cursos ===");
        universidad.listarProfesores();
        
        // 5. Cambiar profesor de un curso y verificar sincronización
        System.out.println("\nCambiar profesor del curso C005 a María Fernández (P003):");
        universidad.asignarProfesorACurso("C005", "P003");

        // Verificar cambios
        System.out.println("Cursos después del cambio:");
        universidad.listarCursos();

        System.out.println("Profesores después del cambio:");
        universidad.listarProfesores();
        
        // 6. Remover un curso y confirmar que ya no aparece en profesor
        System.out.println("\nEliminar curso C004:");
        universidad.eliminarCurso("C004");
        universidad.listarCursos();
        System.out.println("Profesores después de eliminar curso C004:");
        universidad.listarProfesores();
        
        // 7. Remover un profesor y dejar profesor=null en sus cursos
        System.out.println("\nEliminar profesor Ana Martínez (P001):");
        universidad.eliminarProfesor("P001");
        universidad.listarProfesores();
        System.out.println("Cursos después de eliminar profesor P001:");
        universidad.listarCursos();
        
         // 8. Mostrar reporte: cantidad de cursos por profesor
        System.out.println("\nReporte de cursos por profesor:");
        universidad.reporteCursosPorProfesor();

    }
}
