package ReservasCine;

import java.util.function.Function;

public class Sala {
    int id;
    String tipoSala;
    int capacidadTotal;
    int asientosOcupados;
    int asientosDisponibles;
    Pelicula Pelicula;


    public Sala(int id, String tipoSala, int capacidadTotal, int asientosOcupados, Pelicula Pelicula) {
        if (!(tipoSala.equalsIgnoreCase("2d") || tipoSala.equalsIgnoreCase("3d") || tipoSala.equalsIgnoreCase("imax"))) {
            System.out.println("Ingrese un formato de sala valido");
        }
        this.id = id;
        this.tipoSala = tipoSala;
        this.capacidadTotal = capacidadTotal;
        this.asientosOcupados = asientosOcupados;
        this.asientosDisponibles = this.capacidadTotal - this.asientosOcupados;
        this.Pelicula = Pelicula;
    }
    void ocuparAsiento (int cantidadReservar) {
        this.asientosOcupados += cantidadReservar;
        this.asientosDisponibles = this.capacidadTotal - this.asientosOcupados;
        System.out.println("Asiento ocupado exitosamente");
        this.mostrarSala();
    }

    void mostrarSala () {
        System.out.println("\n--- 🎬 Estado Actual de la Sala #" + this.id + " ---");
        System.out.println("Pelicula en proyeccion: " + this.Pelicula.titulo);
        System.out.println("Tipo de Sala: " + this.tipoSala);
        System.out.println("Capacidad Total: " + this.capacidadTotal);
        System.out.println("Asientos Ocupados: " + this.asientosOcupados);
        System.out.println("Asientos Disponibles: " + this.asientosDisponibles);
        System.out.println("------------------------------------------");
    }
}
