package FacadeDesignPattern;

import java.util.concurrent.CopyOnWriteArrayList;

class SeatBooking{
    public void reserveSeat(){
        System.out.println("seat reserved");
    }
}
class Payment{
    public void pay(){
        System.out.println("payment successful");
    }
}
class Ticket{
    public void generate(){
        System.out.println("ticket generated");
    }
}
class Notification{
    public void send(){
        System.out.println("confirmation send");
    }
}
class BookingFacade{
    private SeatBooking seatBooking;
    private Payment payment;
    private Ticket ticket;
    private Notification notification;

    public BookingFacade(){
        seatBooking = new SeatBooking();
        payment = new Payment();
        ticket = new Ticket();
        notification = new Notification();
    }
    public void bookTicket(){
        seatBooking.reserveSeat();

        payment.pay();

        ticket.generate();

        notification.send();
    }
}
public class Main {
    public static void main(String[] args) {
        BookingFacade bookingFacade = new BookingFacade();
        bookingFacade.bookTicket();
    }
}
