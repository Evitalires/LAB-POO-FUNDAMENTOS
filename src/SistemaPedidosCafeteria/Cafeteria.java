package SistemaPedidosCafeteria;

import java.util.ArrayList;

public class Cafeteria {
    String nombre;
    ArrayList<Pedido> pedidos;
    double ventasTotales;

    public Cafeteria(String nombre) {
        this.nombre = nombre;
        this.pedidos = new ArrayList<>();
    }

    void agregarPedidos(Pedido pedido) {
        this.pedidos.add(pedido);
        System.out.println("Pedido con Id: " + pedido.idPedido + ", agregado exitosamente.");
    }
    void mostrarTodosPedidos() {
        System.out.println("Lista de pedidos registrados: ");
        for (Pedido pedido: pedidos) {
            pedido.detallePedido();
        }
    }
    void calcularVentasTotales() {
        System.out.println("--- Calculando las ventas totales ---");
        for (Pedido pedido: pedidos) {
            if(pedido.pedidoEntregado) {
                pedido.calcularTotal();
                ventasTotales += pedido.totalPedido;
            }
        }
    }
}
