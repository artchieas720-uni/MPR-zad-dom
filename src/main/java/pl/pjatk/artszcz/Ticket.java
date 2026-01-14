package pl.pjatk.artszcz;

public class Ticket {
    private TicketStatus status;
    private int clientId;
    private int employeeId;
    private int id;

    public Ticket(TicketStatus status, int clientId, int employeeId, int id) {
        this.status = status;
        this.clientId = clientId;
        this.employeeId = employeeId;
        this.id = id;
    }

    public TicketStatus getStatus() {
        return status;
    }

    public void setStatus(TicketStatus status) {
        this.status = status;
    }

    public int getClientId() {
        return clientId;
    }

    public void setClientId(int clientId) {
        this.clientId = clientId;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
}
