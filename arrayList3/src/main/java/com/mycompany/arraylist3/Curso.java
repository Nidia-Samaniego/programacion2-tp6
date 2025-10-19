/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.arraylist3;

/**
 *
 * @author nidia
 */
class Curso {
    
    private String codigo;
    private String nombre;
    private Profesor profesor;

    public Curso(String codigo, String nombre) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.profesor = null;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public Profesor getProfesor() {
        return profesor;
    }

    // Asigna o cambia profesor, sincronizando ambos lados
    public void setProfesor(Profesor p) {
        if (this.profesor != null) {
            // Quitar este curso de la lista del profesor anterior
            Profesor antiguo = this.profesor;
            this.profesor = null;
            antiguo.eliminarCurso(this);
        }

        this.profesor = p;

        if (p != null && !p.getCursos().contains(this)) {
            p.agregarCurso(this);
        }
    }

    public void mostrarInfo() {
        System.out.println("Código: " + codigo);
        System.out.println("Nombre: " + nombre);
        if (profesor != null) {
            System.out.println("Profesor responsable: " + profesor.getNombre());
        } else {
            System.out.println("Profesor responsable: No asignado");
        }
        System.out.println("-------------------------");
    }
}
    

