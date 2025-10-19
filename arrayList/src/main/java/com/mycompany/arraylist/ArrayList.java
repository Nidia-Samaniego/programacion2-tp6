
package com.mycompany.arraylist;

/**
 *
 * @author nidia
 */

import java.util.List;

public class ArrayList {

    public static void main(String[] args) {
        
        Inventario inventario = new Inventario();
        
         // 1. Crear y agregar productos
        Producto p1 = new Producto("P001", "Manzana", 500, 50, CategoriaProducto.ALIMENTOS);
        Producto p2 = new Producto("P002", "Smartphone", 2500, 20, CategoriaProducto.ELECTRONICA);
        Producto p3 = new Producto("P003", "Camisa", 1200, 35, CategoriaProducto.ROPA);
        Producto p4 = new Producto("P004", "Sofá", 4500, 10, CategoriaProducto.HOGAR);
        Producto p5 = new Producto("P005", "Leche", 300, 40, CategoriaProducto.ALIMENTOS);

        inventario.agregarProducto(p1);
        inventario.agregarProducto(p2);
        inventario.agregarProducto(p3);
        inventario.agregarProducto(p4);
        inventario.agregarProducto(p5);

        // 2. Listar todos los productos
        System.out.println("Listado completo de productos:");
        inventario.listarProductos();

        // 3. Buscar producto por ID y mostrar info
        System.out.println("Buscar producto con ID P003:");
        Producto buscado = inventario.buscarProductoPorId("P003");
        if (buscado != null) {
            buscado.mostrarInfo();
        } else {
            System.out.println("Producto no encontrado.");
        }

        // 4. Filtrar productos por categoría ELECTRONICA
        System.out.println("Productos en categoría ELECTRONICA:");
        List<Producto> electronica = inventario.filtrarPorCategoria(CategoriaProducto.ELECTRONICA);
        if (electronica.isEmpty()) {
            System.out.println("No hay productos en esta categoría.");
        } else {
            for (Producto p : electronica) {
                p.mostrarInfo();
            }
        }

        // 5. Eliminar producto con ID P005 y listar restantes
        System.out.println("Eliminar producto con ID P005:");
        boolean eliminado = inventario.eliminarProducto("P005");
        System.out.println(eliminado ? "Producto eliminado." : "Producto no encontrado.");
        System.out.println("Productos restantes:");
        inventario.listarProductos();

        // 6. Actualizar stock del producto P002
        System.out.println("Actualizar stock del producto P002 a 25:");
        boolean actualizado = inventario.actualizarStock("P002", 25);
        System.out.println(actualizado ? "Stock actualizado." : "Producto no encontrado.");
        Producto actualizadoProducto = inventario.buscarProductoPorId("P002");
        if (actualizadoProducto != null) {
            actualizadoProducto.mostrarInfo();
        }

        // 7. Mostrar total de stock disponible
        int totalStock = inventario.obtenerTotalStock();
        System.out.println("Total de stock disponible en inventario: " + totalStock);

        // 8. Obtener producto con mayor stock
        Producto mayorStock = inventario.obtenerProductoConMayorStock();
        if (mayorStock != null) {
            System.out.println("Producto con mayor stock:");
            mayorStock.mostrarInfo();
        } else {
            System.out.println("No hay productos en el inventario.");
        }

        // 9. Filtrar productos con precio entre \$1000 y \$3000
        System.out.println("Productos con precio entre $1000 y $3000:");
        List<Producto> filtradosPrecio = inventario.filtrarProductosPorPrecio(1000, 3000);
        if (filtradosPrecio.isEmpty()) {
            System.out.println("No hay productos en este rango de precio.");
        } else {
            for (Producto p : filtradosPrecio) {
                p.mostrarInfo();
            }
        }

        // 10. Mostrar categorías disponibles con descripciones
        inventario.mostrarCategoriasDisponibles();
    }
}
        
    
       
       
        
    

