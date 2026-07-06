import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

import controllers.TicketController;
import modelos.TicketSoporte;

public class App {
    public static void main(String[] args) throws Exception {

        TicketController controller = new TicketController();

        List<TicketSoporte> tickets = new ArrayList<>();

        tickets.add(new TicketSoporte("TK-104", "Ana Torres", 5));
        tickets.add(new TicketSoporte("TK-101", "Luis Mora", 2));
        tickets.add(new TicketSoporte("TK-108", "Carlos Vega", 4));
        tickets.add(new TicketSoporte("TK-104", "Ana Torres", 5));
        tickets.add(new TicketSoporte("TK-103", "Luis Andrade", 3));
        tickets.add(new TicketSoporte("TK-107", "Mateo Rojas", 1));
        tickets.add(new TicketSoporte("TK-102", "Sofía Cordero", 4));
        tickets.add(new TicketSoporte("TK-106", "Carlos Mendez", 5));
        tickets.add(new TicketSoporte("TK-105", "Ana Molina", 2));

        System.out.println();
        System.out.println("=======Metodo A========");
        System.out.println("Con prioridad mínima de 3");
        System.out.println();

        Set<TicketSoporte> resultado = controller.filtrarYOrdenarTickets(tickets, 3);

        for (TicketSoporte ticket : resultado) {
            System.out.println(ticket);
        }

        System.out.println();
        System.out.println("=====Metodo B======");
        System.out.println();

        Map<String, Set<String>> cd = controller.agruparCodigosPorPrioridad(tickets);

        for (Map.Entry<String, Set<String>> entry : cd.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }
}
