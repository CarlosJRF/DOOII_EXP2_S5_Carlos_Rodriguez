package com.mycompany.gestioninventariojava1;

class Producto {
    private String codigo;
    private String nombre;
    private String descripcion;
    private double precio;
    private int cantidad;

    public Producto(String codigo, String nombre, String descripcion, double precio, int cantidad) {
    if (codigo == null || codigo.trim().isEmpty()) {
        throw new IllegalArgumentException("El código no puede ser nulo o vacío.");
    }
    if (nombre == null || nombre.trim().isEmpty()) {
        throw new IllegalArgumentException("El nombre no puede ser nulo o vacío.");
    }
    if (precio < 0) {
        throw new IllegalArgumentException("El precio no puede ser negativo.");
    }
    if (cantidad < 0) {
        throw new IllegalArgumentException("La cantidad no puede ser negativa.");
    }

    this.codigo = codigo;
    this.nombre = nombre;
    this.descripcion = descripcion;
    this.precio = precio;
    this.cantidad = cantidad;
}

    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public String getDescripcion() { return descripcion; }
    public double getPrecio() { return precio; }
    public int getCantidad() { return cantidad; }

    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public void setPrecio(double precio) { this.precio = precio; }
    public void setCantidad(int cantidad) { this.cantidad = cantidad; }

    public void actualizarPrecio(double nuevoPrecio) {
        this.precio = nuevoPrecio;
    }

    public void actualizarCantidad(int nuevaCantidad) {
        this.cantidad = nuevaCantidad;
    }

    @Override
    public String toString() {
        return "Código: " + codigo + 
               " | Nombre: " + nombre + 
               " | Descripción: " + descripcion + 
               " | Precio: $" + precio + 
               " | Stock: " + cantidad;
    }
}