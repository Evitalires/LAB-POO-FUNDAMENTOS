package ReservasCine;

public class Pelicula {
    String titulo;
    String genero;
    String sinopsis;
    int entradasDisponibles;

    public Pelicula(String titulo, String genero, String sinopsis, int entradasDisponibles) {
        this.titulo = titulo;
        this.genero = genero;
        this.sinopsis = sinopsis;
        this.entradasDisponibles = entradasDisponibles;
    }
    boolean reservar(int cantidad) {
        if(entradasDisponibles == cantidad) {
            System.out.println("Ultimas entradas exitosamente reservadas!");
            entradasDisponibles -= cantidad;
            return true;
        } else if (entradasDisponibles < cantidad) {
            System.out.println("Error en reserva!");
            System.out.println("Actualmente tenemos disponibles: " + entradasDisponibles);
        } else {
            System.out.println("Reserva exitosa!");
            entradasDisponibles -= cantidad;
            return true;
        }
        return false;
    }
    void venderEntrada(int cantidad) {
        if(entradasDisponibles > 0) {
            reservar(cantidad);
        } else {
            System.out.println("Entradas agotadas");
        }
    }
    void mostrarInformacion() {
        System.out.println("--- Informacion Pelicula ---");
        System.out.println("Pelicula: " + titulo);
        System.out.println("Genero: " + genero);
        System.out.println("Sinopsis: " + sinopsis);
    }
}
