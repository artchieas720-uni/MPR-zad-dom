package pl.pjatk.artszcz;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TicketServiceNoMockTest {

    @Test
    void shouldHandleTicketFlowWithoutMocks() {

        // GIVEN
        TicketStorage storage = new TicketStorage();
        TicketService service = new TicketService(storage);

        int clientId = 5;
        int employeeId = 12;

        // WHEN
        Ticket ticket = service.createTicket(clientId);
        service.assignEmployee(ticket.getId(), employeeId);
        service.changeStatus(ticket.getId(), TicketStatus.DONE);

        // THEN
        Ticket loaded = service.getTicket(ticket.getId());

        assertEquals(clientId, loaded.getClientId());
        assertEquals(employeeId, loaded.getEmployeeId());
        assertEquals(TicketStatus.DONE, loaded.getStatus());
    }
}
