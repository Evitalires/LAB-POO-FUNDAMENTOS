package SistemaPedidosCafeteria;

public class Producto {
    String nombre;
    double precio;
    int ventasAcumuladas;

    public Producto(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }
    void marcarVenta() {
        ventasAcumuladas ++;
    }
    void mostrarInformacion() {
        System.out.println("--- Informacion Producto ---");
        System.out.println("Nombre: " + this.nombre);
        System.out.println("Precio: $" + this.precio);
        System.out.println("Ventas Acumuladas: " + this.ventasAcumuladas);
    }
}
