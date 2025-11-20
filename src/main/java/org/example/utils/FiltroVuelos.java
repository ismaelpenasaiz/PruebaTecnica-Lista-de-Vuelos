package org.example.utils;

import org.example.entities.Vuelo;
import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

//Clase con el metodo de filtro.
public class FiltroVuelos {

    //Pedimos una Lista donde recoger los vuelos con el rango de fechas.
    public static List<Vuelo> filtrarVuelos(List<Vuelo> vuelos,
                                            LocalDate fechaInicio,
                                            LocalDate fechaFin) {

        return vuelos.stream().filter(v -> {
            LocalDate salida = v.getFechaSalida();
                //Si ambas son null devuelve todos.
                if (fechaInicio == null && fechaFin == null)
                    return true;
                //Si fechaInicio es null devuelve hasta fechaFin.
                if (fechaInicio == null)
                    return !salida.isAfter(fechaFin);
                //Si fechaFin es null devuelve desde fechaInicio en adelante.
                if (fechaFin == null)
                    return !salida.isBefore(fechaInicio);
                //Si ambas tienen valor devuelve los vuelos entre las fechas.
                return ( !salida.isBefore(fechaInicio) && !salida.isAfter(fechaFin) );
            })
            .sorted(Comparator.comparing(Vuelo::getFechaSalida))
            .collect(Collectors.toList());
    }
}