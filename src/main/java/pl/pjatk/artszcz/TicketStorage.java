package pl.pjatk.artszcz;

import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Optional;

@Component
public class TicketStorage {

    private ArrayList<Ticket> tickets = new ArrayList<>();
    private int IdOfTicket = 1;

    public Ticket save(Ticket ticket ) {
        ticket.setId(IdOfTicket++);
        tickets.add(ticket);
        return ticket;
    }

    public ArrayList<Ticket> getAllTickets() {
        return tickets;
    }

    public Optional<Ticket> getTicketById(int id) {
        return tickets.stream()
                .filter(ticket -> ticket.getId() == id)
                .findFirst();
    }




}
