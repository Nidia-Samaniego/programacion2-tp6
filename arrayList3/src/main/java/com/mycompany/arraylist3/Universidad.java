/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.arraylist3;

/**
 *
 * @author nidia
 */
import java.util.ArrayList;
import java.util.List;

class Universidad {
     private String nombre;
    private List<Profesor> profesores;
    private List<Curso> cursos;

    public Universidad(String nombre) {
        this.nombre = nombre;
        this.profesores = new ArrayList<>();
        this.cursos = new ArrayList<>();
    }

    public void agregarProfesor(Profesor p) {
        if (!profesores.contains(p)) {
            profesores.add(p);
        }
    }

    public void agregarCurso(Curso c) {
        if (!cursos.contains(c)) {
            cursos.add(c);
        }
    }

    public Profesor buscarProfesorPorId(String id) {
        for (Profesor p : profesores) {
            if (p.getId().equalsIgnoreCase(id)) {
                return p;
            }
        }
        return null;
    }

    public Curso buscarCursoPorCodigo(String codigo) {
        for (Curso c : cursos) {
            if (c.getCodigo().equalsIgnoreCase(codigo)) {
                return c;
            }
        }
        return null;
    }

    // Asigna profesor a curso usando setProfesor del curso
    public boolean asignarProfesorACurso(String codigoCurso, String idProfesor) {
        Curso curso = buscarCursoPorCodigo(codigoCurso);
        Profesor profesor = buscarProfesorPorId(idProfesor);

        if (curso == null) {
            System.out.println("Curso con código " + codigoCurso + " no encontrado.");
            return false;
        }
        if (profesor == null) {
            System.out.println("Profesor con ID " + idProfesor + " no encontrado.");
            return false;
        }

        curso.setProfesor(profesor);
        return true;
    }

    // Lista todos los profesores y sus cursos
    public void listarProfesores() {
        if (profesores.isEmpty()) {
            System.out.println("No hay profesores en la universidad.");
            return;
        }
        System.out.println("Listado de profesores:");
        for (Profesor p : profesores) {
            p.mostrarInfo();
            p.listarCursos();
            System.out.println();
        }
    }

    // Lista todos los cursos y su profesor
    public void listarCursos() {
        if (cursos.isEmpty()) {
            System.out.println("No hay cursos en la universidad.");
            return;
        }
        System.out.println("Listado de cursos:");
        for (Curso c : cursos) {
            c.mostrarInfo();
        }
    }

    // Elimina curso y rompe la relación con profesor
    public boolean eliminarCurso(String codigo) {
        Curso curso = buscarCursoPorCodigo(codigo);
        if (curso == null) {
            return false;
        }
        // Romper relación bidireccional
        curso.setProfesor(null);
        cursos.remove(curso);
        return true;
    }

    // Elimina profesor y deja null los cursos que dictaba
    public boolean eliminarProfesor(String id) {
        Profesor profesor = buscarProfesorPorId(id);
        if (profesor == null) {
            return false;
        }
        // Dejar null los cursos que dictaba
        List<Curso> cursosDictados = new ArrayList<>(profesor.getCursos());
        for (Curso c : cursosDictados) {
            c.setProfesor(null);
        }
        profesores.remove(profesor);
        return true;
    }

    // Reporte: cantidad de cursos por profesor
    public void reporteCursosPorProfesor() {
        System.out.println("Reporte de cantidad de cursos por profesor:");
        for (Profesor p : profesores) {
            System.out.println("Profesor " + p.getNombre() + " dicta " + p.getCursos().size() + " curso(s).");
        }
    }
}
    

