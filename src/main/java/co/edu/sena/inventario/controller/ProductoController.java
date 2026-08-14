package co.edu.sena.inventario.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import co.edu.sena.inventario.model.Producto;

@RestController
@RequestMapping("/productos")
public class ProductoController {

    private final List<Producto> productos = new ArrayList<>(List.of(

        new Producto(1L, "Arroz", "Arroz blanco de calidad", 2500.0, 100),

        new Producto(2L, "Frijol", "Frijol negro orgánico", 3500.0, 50),

        new Producto(3L, "Maíz", "Maíz amarillo premium", 2000.0, 75),

        new Producto(4L, "Lentejas", "Lentejas de buena calidad", 3000.0, 60),

        new Producto(5L, "Aceite", "Aceite vegetal", 8500.0, 40),

        new Producto(6L, "Azúcar", "Azúcar blanca", 4500.0, 80)

    ));

    // GET - listar todos
    @GetMapping
    public List<Producto> listarProductos() {
        return productos;
    }

    // GET - buscar por ID
    @GetMapping("/{id}")
    public Producto buscarProducto(@PathVariable Long id) {

        for (Producto producto : productos) {
            if (producto.getId().equals(id)) {
                return producto;
            }
        }

        return null;
    }

    // POST - agregar producto
    @PostMapping
    public Producto agregarProducto(@RequestBody Producto producto) {

        productos.add(producto);

        return producto;
    }

    // PUT - actualizar producto
    @PutMapping("/{id}")
    public Producto actualizarProducto(
            @PathVariable Long id,
            @RequestBody Producto productoActualizado) {

        for (int i = 0; i < productos.size(); i++) {

            if (productos.get(i).getId().equals(id)) {

                productoActualizado.setId(id);

                productos.set(i, productoActualizado);

                return productoActualizado;
            }
        }

        return null;
    }

    // DELETE - eliminar producto
    @DeleteMapping("/{id}")
    public String eliminarProducto(@PathVariable Long id) {

        for (Producto producto : productos) {

            if (producto.getId().equals(id)) {

                productos.remove(producto);

                return "Producto eliminado correctamente";
            }
        }

        return "Producto no encontrado";
    }
}