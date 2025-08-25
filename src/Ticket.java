public class Ticket {

    private  int TicketId;

    private  Train train;

    private User user;

    private  int SeatBooked;

    private  static  int count=1001;

    public Ticket(int seatBooked,  Train train, User user) {
        SeatBooked = seatBooked;
        TicketId = count++;
        this.train = train;
        this.user = user;
    }

    public static int getCount() {
        return count;
    }

    public static void setCount(int count) {
        Ticket.count = count;
    }

    public int getSeatBooked() {
        return SeatBooked;
    }

    public void setSeatBooked(int seatBooked) {
        SeatBooked = seatBooked;
    }

    public int getTicketId() {
        return TicketId;
    }

    public void setTicketId(int ticketId) {
        TicketId = ticketId;
    }

    public Train getTrain() {
        return train;
    }

    public void setTrain(Train train) {
        this.train = train;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    @Override
    public String toString() {return "Ticket ID: "+TicketId +
            " | Train:"+train.getName()+" | Route:"+train.getSource()+" -> "+train.getDestination()+
            "| Seats: "+SeatBooked+" | Booked By: "+user.getFullName();
    }

}
