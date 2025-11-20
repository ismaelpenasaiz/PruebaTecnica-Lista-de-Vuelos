package org.example;

import org.example.entities.Vuelo;
import org.example.utils.FiltroVuelos;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Main {
    //Aqui se debe indicar el rango de fechas, puede ser null tambien.
    private static LocalDate fechaInicio = LocalDate.of(2024, 1, 1);
    private static LocalDate fechaFin = LocalDate.of(2025, 6, 10);

    public static void main(String[] args) {

        List<Vuelo> vuelos = listaVuelos();

        System.out.println("Lista completa de los vuelos: ");
        vuelos.forEach(System.out::println);

        System.out.println("\nVuelos entre las fechas asignadas: ");
        List<Vuelo> vuelosEntreFechas = FiltroVuelos.filtrarVuelos(vuelos, fechaInicio, fechaFin);
        vuelosEntreFechas.forEach(System.out::println);
    }


    private static List<Vuelo> listaVuelos() {
        List<Vuelo> lista = new ArrayList<>();

        lista.add(new Vuelo(1, "H001-V", "Iberia", "Madrid", "New York",
                LocalDate.of(2024, 2, 8), LocalDate.of(2024, 2, 8)));

        lista.add(new Vuelo(2, "H002-V", "Turkish Airlines", "Oslo", "Estambul",
                LocalDate.of(2024, 4, 11), LocalDate.of(2024, 4, 11)));

        lista.add(new Vuelo(3, "H003-V", "Ryanair", "New York", "Madrid",
                LocalDate.of(2024, 6, 25), LocalDate.of(2024, 6, 26)));

        lista.add(new Vuelo(4, "H004-V", "Air Europa", "Berlin", "Madrid",
                LocalDate.of(2024, 10, 20), LocalDate.of(2024, 10, 20)));

        lista.add(new Vuelo(5, "H005-V", "Fly Emirates", "Abu Dabi", "Madrid",
                LocalDate.of(2024, 12, 15), LocalDate.of(2024, 12, 15)));

        lista.add(new Vuelo(6, "H006-V", "Iberia", "Madrid", "París",
                LocalDate.of(2025, 1, 21), LocalDate.of(2025, 1, 21)));

        lista.add(new Vuelo(7, "H007-V", "Ryanair", "París", "Madrid",
                LocalDate.of(2025, 5, 5), LocalDate.of(2025, 5, 5)));

        lista.add(new Vuelo(8, "H008-V", "Ryanair", "Barcelona", "Madrid",
                LocalDate.of(2025, 6, 1), LocalDate.of(2025, 6, 2)));

        lista.add(new Vuelo(9, "H009-V", "Fly Emirates", "Barcelona", "Abu Dabi",
                LocalDate.of(2025, 9, 30), LocalDate.of(2025, 9, 30)));

        lista.add(new Vuelo(10, "H010-V", "Qatar Airways", "Doha", "Madrid",
                LocalDate.of(2025, 10, 8), LocalDate.of(2025, 10, 9)));

        return lista;
    }
}