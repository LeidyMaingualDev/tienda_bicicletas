package model;

public class Bicicleta {

    // Atributos
    private Integer id;
    private String marca;
    private Long precio;
    private Integer disponibles;

    // Constructor para insertar nueva bicicleta (sin ID)
    public Bicicleta(String marca, Long precio, Integer disponibles) {
        this.marca = marca;
        this.precio = precio;
        this.disponibles = disponibles;
    }

    // Constructor completo (para listar desde la base)
    public Bicicleta(Integer id, String marca, Long precio, Integer disponibles) {
        this.id = id;
        this.marca = marca;
        this.precio = precio;
        this.disponibles = disponibles;
    }

    // Getters
    public Integer getId() {
        return id;
    }

    public String getMarca() {
        return marca;
    }

    public Long getPrecio() {
        return precio;
    }

    public Integer getDisponibles() {
        return disponibles;
    }
}
