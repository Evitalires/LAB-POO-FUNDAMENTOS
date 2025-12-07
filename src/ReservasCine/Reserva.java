package ReservasCine;

import java.util.Scanner;

public class Reserva {
    static Scanner sc = new Scanner(System.in);

    Pelicula Pelicula;
    Sala Sala;
    String cliente;

    public Reserva(Pelicula Pelicula, Sala Sala, String cliente) {
        this.Pelicula = Pelicula;
        this.Sala = Sala;
        this.cliente = cliente;
    }
    void inicializar() {
        System.out.println("Le gustaria conocer nuestra cartelera? Escriba si/no: ");
        String conocerCartelera = sc.nextLine();
        if(conocerCartelera.equalsIgnoreCase("si")) {
            Pelicula.mostrarInformacion();
            Sala.mostrarSala();
            int cantidadEntradas = venderEntradas();
            boolean reservaExitosa = Pelicula.reservar(cantidadEntradas);

            while (!reservaExitosa) {
                System.out.println(cliente + ", Actualmente hay: " + Pelicula.entradasDisponibles + " entradas disponibles");
                cantidadEntradas = reservarEntradas();
                reservaExitosa = Pelicula.reservar(cantidadEntradas);
            }
            Sala.ocuparAsiento(cantidadEntradas);
            System.out.println(cliente+ ", Reserva Exitosa!");
            Sala.mostrarSala();
        }
    }
    static int venderEntradas() {
        System.out.println("Le gustaria reservar entradas para la pelicula? Escriba si/no: ");
        String conocerReservas  = sc.nextLine();
        if(conocerReservas.equalsIgnoreCase("si")) {
            return reservarEntradas();
        } else {
            return 0;
        }
    }
    static int reservarEntradas () {
        int cantidadEntradas;
        System.out.println("Escriba las entradas a reservar: ");
        return cantidadEntradas = sc.nextInt();
    }

}
