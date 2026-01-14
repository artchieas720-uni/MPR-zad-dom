package pl.pjatk.artszcz;

import org.springframework.stereotype.Service;

@Service
public class TicketService {

    private final TicketStorage storage;

    public TicketService(TicketStorage storage) {
        this.storage = storage;
    }

    //  tworzenie nowego zgłoszenia
    public Ticket createTicket(int clientId) {
        Ticket ticket = new Ticket(
                TicketStatus.NEW,
                clientId,
                0,
                0
        );
        return storage.save(ticket);
    }

    //  zmiana statusu
    public void changeStatus(int ticketId, TicketStatus status) {
        Ticket ticket = storage.getTicketById(ticketId)
                .orElseThrow(() -> new RuntimeException("Ticket not found"));
        ticket.setStatus(status);
    }

    //  zmiana pracownika
    public void assignEmployee(int ticketId, int employeeId) {
        Ticket ticket = storage.getTicketById(ticketId)
                .orElseThrow(() -> new RuntimeException("Ticket not found"));
        ticket.setEmployeeId(employeeId);
    }

    //  wypisanie zgłoszenia po ID
    public Ticket getTicket(int ticketId) {
        return storage.getTicketById(ticketId)
                .orElseThrow(() -> new RuntimeException("Ticket not found"));
    }

}
