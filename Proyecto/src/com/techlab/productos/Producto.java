package com.techlab.productos;

public class Producto {

  private static int idContador = 1;

  private int id;
  private String nombre;
  private double precio;
  private int stock;

  public Producto(String nombre, double precio, int stock) {
    this.nombre = nombre;
    this.precio = precio;
    this.stock = stock;

    id = idContador;
    idContador++;
  }

  public Producto(int id, String nombre, double precio, int stock) {
    this.id = id;
    this.nombre = nombre;
    this.precio = precio;
    this.stock = stock;
  }

  public String toString() {

    return String.format("ID: %d | Nombre: %s | Precio: %.2f | Stock: %d",
        id, nombre, precio, stock);
  }

  public int getId() {
    return id;
  }

  public String getNombre() {
    return nombre;
  }

  public void setNombre(String nombre) {
    this.nombre = nombre;
  }

  public double getPrecio() {
    return precio;
  }

  public void setPrecio(double precio) {
    this.precio = precio;
  }

  public int getStock() {
    return stock;
  }

  public void setStock(int stock) {
    this.stock = stock;
  }

  public void reducirStock(int cantidad) {
    stock -= cantidad;
  }

  public double precioTotal() {
    return precio * stock;
  }
}
