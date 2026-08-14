package co.edu.sena.inventario.model;

public class Productor {

    private Long id;
    private String nombre;
    private String municipio;
    private String producto;

    public Productor(Long id, String nombre, String municipio, String producto) {
        this.id = id;
        this.nombre = nombre;
        this.municipio = municipio;
        this.producto = producto;
    }

    public Long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getMunicipio() {
        return municipio;
    }

    public String getProducto() {
        return producto;
    }
}