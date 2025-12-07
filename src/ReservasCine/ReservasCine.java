package ReservasCine;

import java.util.Scanner;

public class ReservasCine {
    static Scanner sc = new Scanner(System.in);
    public static void inicializar() {
        System.out.println("---Bienvenido al CineGeneration---");
        Pelicula pelicula1 = new Pelicula("Terminator", "Accion", "Sobrevive a punta de cañonazos", 30);
        Sala sala1 = new Sala(1245, "2d", 58, 15, pelicula1);
        Reserva reserva1 = new Reserva(pelicula1, sala1, "Antonia");
        reserva1.inicializar();
    }
}
