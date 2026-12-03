class TicketNode {
    int ticketId;
    String customerName;
    String movieName;
    String seatNumber;
    String bookingTime;
    TicketNode next;

    public TicketNode(int ticketId, String customerName, String movieName, String seatNumber, String bookingTime) {
        this.ticketId = ticketId;
        this.customerName = customerName;
        this.movieName = movieName;
        this.seatNumber = seatNumber;
        this.bookingTime = bookingTime;
    }
}

class TicketReservationCircularList {
    private TicketNode head;
    private TicketNode tail;
    private int totalTickets = 0;

    public void addTicket(int ticketId, String customerName, String movieName, String seatNumber, String bookingTime) {
        TicketNode newNode = new TicketNode(ticketId, customerName, movieName, seatNumber, bookingTime);
        if (head == null) {
            head = tail = newNode;
            newNode.next = head;
        } else {
            tail.next = newNode;
            tail = newNode;
            tail.next = head;
        }
        totalTickets++;
    }

    public boolean removeTicket(int ticketId) {
        if (head == null) return false;
        TicketNode curr = head;
        TicketNode prev = tail;
        do {
            if (curr.ticketId == ticketId) {
                if (head == tail) {
                    head = tail = null;
                } else if (curr == head) {
                    head = head.next;
                    tail.next = head;
                } else if (curr == tail) {
                    tail = prev;
                    tail.next = head;
                } else {
                    prev.next = curr.next;
                }
                curr.next = null;
                totalTickets--;
                return true;
            }
            prev = curr;
            curr = curr.next;
        } while (curr != head);
        return false;
    }

    public void displayTickets() {
        if (head == null) {
            System.out.println("No tickets booked.");
            return;
        }
        TicketNode temp = head;
        do {
            System.out.println("Ticket ID: " + temp.ticketId + " | Customer: " + temp.customerName + " | Movie: " + temp.movieName + " | Seat: " + temp.seatNumber + " | Time: " + temp.bookingTime);
            temp = temp.next;
        } while (temp != head);
    }

    public void searchTickets(String query) {
        if (head == null) {
            System.out.println("No tickets booked.");
            return;
        }
        TicketNode temp = head;
        boolean found = false;
        do {
            if (temp.customerName.equalsIgnoreCase(query) || temp.movieName.equalsIgnoreCase(query)) {
                System.out.println("Ticket ID: " + temp.ticketId + " | Customer: " + temp.customerName + " | Movie: " + temp.movieName + " | Seat: " + temp.seatNumber);
                found = true;
            }
            temp = temp.next;
        } while (temp != head);
        if (!found) System.out.println("No tickets found for: " + query);
    }

    public int getTotalTickets() {
        return totalTickets;
    }
}

public class Problem9_OnlineTicketReservation {
    public static void main(String[] args) {
        TicketReservationCircularList system = new TicketReservationCircularList();
        system.addTicket(501, "Alice", "Inception", "A1", "18:00");
        system.addTicket(502, "Bob", "Interstellar", "B4", "20:30");
        system.addTicket(503, "Charlie", "Inception", "A2", "18:00");

        system.displayTickets();
        System.out.println("Total Booked Tickets: " + system.getTotalTickets());
        system.searchTickets("Inception");
        system.removeTicket(502);
        System.out.println("After Cancellation:");
        system.displayTickets();
    }
}
