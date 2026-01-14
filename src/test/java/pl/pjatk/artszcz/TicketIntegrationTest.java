package pl.pjatk.artszcz;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class TicketIntegrationTest {

    @Autowired
    private TicketService service;

    @Test
    void fullTicketFlowTest() {

        // GIVEN
        int clientId = 10;
        int employeeId = 7;

        // WHEN
        Ticket ticket = service.createTicket(clientId);
        service.assignEmployee(ticket.getId(), employeeId);
        service.changeStatus(ticket.getId(), TicketStatus.IN_PROGRESS);

        // THEN
        Ticket loaded = service.getTicket(ticket.getId());

        assertNotNull(loaded.getId());
        assertEquals(clientId, loaded.getClientId());
        assertEquals(employeeId, loaded.getEmployeeId());
        assertEquals(TicketStatus.IN_PROGRESS, loaded.getStatus());
    }
}
