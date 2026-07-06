package controllers;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

import modelos.TicketSoporte;

public class TicketController {

  public Set<TicketSoporte> filtrarYOrdenarTickets(List<TicketSoporte> tickets, int prioridadMinima) {
    Set<TicketSoporte> ticketsPrioridad = new TreeSet<>((t1, t2) -> {
      int compP = Integer.compare(t2.getPrioridad(), t1.getPrioridad());
      if (compP != 0) {
        return compP;
      }
      int compN = t1.getTecnico().compareToIgnoreCase(t2.getTecnico());
      if (compN != 0) {
        return compN;
      }
      return 0;
    });
    for (TicketSoporte ticket : tickets) {
      if (ticket.getPrioridad() >= prioridadMinima) {
        ticketsPrioridad.add(ticket);
      }
    }
    return ticketsPrioridad;

  }

  public Map<String, Set<String>> agruparCodigosPorPrioridad(List<TicketSoporte> tickets) {
    Map<String, Set<String>> mapa = new TreeMap<>();

    Set<String> alta = new LinkedHashSet<>();
    Set<String> media = new LinkedHashSet<>();
    Set<String> baja = new LinkedHashSet<>();

    mapa.put("ALTA", alta);
    mapa.put("MEDIA", media);
    mapa.put("BAJA", baja);

    for (TicketSoporte ticket : tickets) {
      String nombre = ticket.getCodigo().split("-")[1];
      if (ticket.getPrioridad() >= 4) {
        alta.add(nombre);
      } else if (ticket.getPrioridad() >= 2) {
        media.add(nombre);
      } else {
        baja.add(nombre);
      }
    }
    return mapa;
  }
}
