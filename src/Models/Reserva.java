package Models;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Reserva {
    private int codigo = 0;
    private static int reservasCreadas = 0;
    private Usuario usuario;
    private Vivienda vivienda;
    private LocalDate fechaEntrada;
    private LocalDate fechaSalida;
    private long numNoches;
    private int numHuespedes;
    private double precioNoche;
    private double precioTotal;

    public Reserva(int codigo, Usuario usuario, Vivienda vivienda, LocalDate fechaEntrada, LocalDate fechaSalida, int numHuespedes) {
        reservasCreadas++;
        this.codigo = codigo + reservasCreadas;
        this.usuario = usuario;
        this.vivienda = vivienda;
        this.fechaEntrada = fechaEntrada;
        this.fechaSalida = fechaSalida;
        this.numHuespedes = numHuespedes;

        this.numNoches = ChronoUnit.DAYS.between(fechaEntrada, fechaSalida);
        /*//TODO añadir precio noche en vivienda
        this.precioNoche = vivienda.getPrecioNoche();
        this.precioTotal = this.numNoches * this.precioNoche;*/
    }
}
