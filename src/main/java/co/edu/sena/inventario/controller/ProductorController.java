package co.edu.sena.inventario.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import co.edu.sena.inventario.model.Productor;

@RestController
@RequestMapping("/productores")
public class ProductorController {

    private final List<Productor> productores = List.of(
        new Productor(1L, "Carlos Rodriguez", "Mosquera", "Papa"),
        new Productor(2L, "Ana Martinez", "Funza", "Tomate"),
        new Productor(3L, "Luis Gomez", "Madrid", "Fresa")
    );

    @GetMapping
    public List<Productor> listarProductores() {
        return productores;
    }

    @GetMapping("/{id}")
    public Productor buscarProductor(@PathVariable Long id) {

        for (Productor productor : productores) {
            if (productor.getId().equals(id)) {
                return productor;
            }
        }

        return null;
    }
}