package SistemaPedidosCafeteria;

public class Main {
    public static void iniciar () {
        Cafeteria CafeteriaMargarita = new Cafeteria("Margarita");
        System.out.println("Bienvenido al sistema de pedidos para la cafeteria " + CafeteriaMargarita.nombre);

        //Crear productos
        Producto producto1 = new Producto("Coca-cola", 3000);
        Producto producto2 = new Producto("Chocoramo", 3000);
        Producto producto3 = new Producto("Ramen", 16000);
        Producto producto4 = new Producto("Lechona pequena", 12000);
        Producto producto5 = new Producto("Detergente 250g", 4000);

        //Creacion de pedidos
        Pedido pedido1 = new Pedido(false, producto1, 12);
        CafeteriaMargarita.agregarPedidos(pedido1);
        Pedido pedido2 = new Pedido(false, producto3, 13);
        CafeteriaMargarita.agregarPedidos(pedido2);
        Pedido pedido3 = new Pedido(false, producto4, 14);
        CafeteriaMargarita.agregarPedidos(pedido3);
        Pedido pedido4 = new Pedido(false, producto2, 15);
        CafeteriaMargarita.agregarPedidos(pedido4);

        //Modificacion Pedidos
        pedido1.addProductos(producto2);
        pedido1.addProductos(producto3);
        pedido1.addProductos(producto2);
        pedido1.addProductos(producto2);
        pedido1.detallePedido();

        pedido2.addProductos(producto2);
        pedido2.addProductos(producto4);
        pedido2.addProductos(producto4);
        pedido2.addProductos(producto2);
        pedido2.detallePedido();

        pedido3.addProductos(producto4);
        pedido3.addProductos(producto4);
        pedido3.detallePedido();

        pedido4.addProductos(producto5);
        pedido4.addProductos(producto5);
        pedido4.addProductos(producto5);
        pedido4.addProductos(producto1);
        pedido4.detallePedido();


        //Entregar algunos pedidos
        pedido4.entregarPedido();
        pedido3.entregarPedido();

        //Ventas totales
        CafeteriaMargarita.calcularVentasTotales();
        CafeteriaMargarita.mostrarTodosPedidos();

        //Mostrar informacion Productos
        producto1.mostrarInformacion();
        producto2.mostrarInformacion();
        producto3.mostrarInformacion();
        producto4.mostrarInformacion();
        producto5.mostrarInformacion();
    }
}
