/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.arraylist2;

/**
 *
 * @author nidia
 */
import java.util.List;
public class ArrayList2 {

    public static void main(String[] args) {
        
        // 1. Crear biblioteca
        Biblioteca biblioteca = new Biblioteca("Biblioteca Central");

        // 2. Crear autores
        Autor autor1 = new Autor("A001", "Gabriel García Márquez", "Colombiano");
        Autor autor2 = new Autor("A002", "Isabel Allende", "Chilena");
        Autor autor3 = new Autor("A003", "J.K. Rowling", "Británica");
        
          // 3. Agregar libros a la biblioteca
        biblioteca.agregarLibro("ISBN001", "Cien años de soledad", 1967, autor1);
        biblioteca.agregarLibro("ISBN002", "El amor en los tiempos del cólera", 1985, autor1);
        biblioteca.agregarLibro("ISBN003", "La casa de los espíritus", 1982, autor2);
        biblioteca.agregarLibro("ISBN004", "Harry Potter y la piedra filosofal", 1997, autor3);
        biblioteca.agregarLibro("ISBN005", "Harry Potter y la cámara secreta", 1998, autor3);
        
         // 4. Listar todos los libros
        System.out.println("Listado de todos los libros:");
        biblioteca.listarLibros();
        
           // 5. Buscar libro por ISBN
        System.out.println("Buscar libro con ISBN 'ISBN003':");
        Libro libroBuscado = biblioteca.buscarLibroPorIsbn("ISBN003");
        if (libroBuscado != null) {
            libroBuscado.mostrarInfo();
        } else {
            System.out.println("Libro no encontrado.");
        }
        
        // 6. Filtrar libros por año
        int anioBusqueda = 1997;
        System.out.println("Libros publicados en el año " + anioBusqueda + ":");
        List<Libro> librosPorAnio = biblioteca.filtrarLibrosPorAnio(anioBusqueda);
        if (librosPorAnio.isEmpty()) {
            System.out.println("No se encontraron libros publicados en ese año.");
        } else {
            for (Libro l : librosPorAnio) {
                l.mostrarInfo();
            }
        }
        
          // 7. Eliminar libro por ISBN
        System.out.println("Eliminar libro con ISBN 'ISBN002':");
        boolean eliminado = biblioteca.eliminarLibro("ISBN002");
        System.out.println(eliminado ? "Libro eliminado." : "Libro no encontrado.");
        
         // Listar libros restantes
        System.out.println("Libros restantes en la biblioteca:");
        biblioteca.listarLibros();
        
        // 8. Mostrar cantidad total de libros
        System.out.println("Cantidad total de libros en la biblioteca: " + biblioteca.obtenerCantidadLibros());

        // 9. Mostrar autores disponibles
        biblioteca.mostrarAutoresDisponibles();

    }
}
