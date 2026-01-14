package pl.pjatk.artszcz;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class TicketServiceTest {

    @Mock
    private TicketStorage storage;

    @InjectMocks
    private TicketService service;

    @Test
    void shouldCreateNewTicket() {

        // GIVEN
        Ticket savedTicket = new Ticket(TicketStatus.NEW, 1, 0, 1);
        when(storage.save(org.mockito.ArgumentMatchers.any()))
                .thenReturn(savedTicket);

        // WHEN
        Ticket result = service.createTicket(1);

        // THEN
        assertEquals(TicketStatus.NEW, result.getStatus());
        assertEquals(1, result.getClientId());
        assertEquals(0, result.getEmployeeId());
    }

    @Test
    void shouldChangeTicketStatus() {

        // GIVEN
        Ticket ticket = new Ticket(TicketStatus.NEW, 1, 0, 1);
        when(storage.getTicketById(1))
                .thenReturn(Optional.of(ticket));

        // WHEN
        service.changeStatus(1, TicketStatus.DONE);

        // THEN
        assertEquals(TicketStatus.DONE, ticket.getStatus());
    }

    @Test
    void shouldAssignEmployee() {

        // GIVEN
        Ticket ticket = new Ticket(TicketStatus.NEW, 1, 0, 1);
        when(storage.getTicketById(1))
                .thenReturn(Optional.of(ticket));

        // WHEN
        service.assignEmployee(1, 99);

        // THEN
        assertEquals(99, ticket.getEmployeeId());
    }

    @Test
    void shouldThrowExceptionWhenTicketNotFound() {

        // GIVEN
        when(storage.getTicketById(1))
                .thenReturn(Optional.empty());

        // WHEN + THEN
        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> service.getTicket(1)
        );

        assertEquals("Ticket not found", exception.getMessage());
    }
}
