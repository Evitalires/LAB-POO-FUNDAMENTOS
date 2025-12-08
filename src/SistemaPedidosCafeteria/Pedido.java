package SistemaPedidosCafeteria;

import java.util.ArrayList;

public class Pedido {
    int idPedido;
    ArrayList<Producto> productos;
    int cantidadProductos;
    boolean pedidoEntregado;
    double totalPedido;

    public Pedido(boolean pedidoEntregado, Producto producto, int idPedido) {
        this.pedidoEntregado = pedidoEntregado;
        this.idPedido = idPedido;
        this.productos = new ArrayList<>();
        this.addProductos(producto);
    }
    void addProductos(Producto producto) {
        this.productos.add(producto);
        this.cantidadProductos ++;
    }
    void entregarPedido() {
        this.pedidoEntregado = true;
        System.out.println("Pedido Entregado Exitosamente!");
    }

    void calcularTotal() {
        for(Producto producto: this.productos) {
            producto.marcarVenta();
            totalPedido += producto.precio;
        }
        System.out.println("El total del pedido " + this.idPedido + " es: $ " + totalPedido);
    }
    void detallePedido() {
        System.out.println("Detalle del pedido " + this.idPedido + ": ");
        for(Producto producto: this.productos) {
            System.out.println(producto.nombre + " $" + producto.precio);
        }
        mostrarCantidadProductos();
    }
    void mostrarCantidadProductos () {
        System.out.println("El total de productos en el pedido " + this.idPedido + " es: " + this.cantidadProductos);
    }
}
