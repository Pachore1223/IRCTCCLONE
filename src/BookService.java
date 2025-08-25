import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class BookService {

    private List<Train> trains = new ArrayList<>();
    private List<Ticket> tickets = new ArrayList<>();


    public BookService() {
        trains.add(new Train("noida", "rajdhani-Express", "delhi", 250, 1001));

        trains.add(new Train("noida", "rajdhani-Express", "delhi", 250, 1001));
        trains.add(new Train("dehradhun", "tejas", "jaipur", 250, 1001));
        trains.add(new Train(" mumbai", "Superfast", "argra", 250, 1001));
        trains.add(new Train("pune", "vandebhart", "ajmer", 250, 1001));
        trains.add(new Train(" hydrabad", "Indianways", "jodpur", 250, 1001));


    }

    public List<Train> SearchTrain(String source, String destination) {
        List<Train> res = new ArrayList<>();
        for (Train train : trains) {
            if (train.getSource().equalsIgnoreCase(source) && train.getDestination().equalsIgnoreCase(destination)) {
                res.add(train);

            }
        }
        return res;


    }

    public List<Ticket> BookTicket(User user, int TrainId, int Seatcount) {


        for (Train train : trains) {
            if (train.getTrainId() == TrainId) {
                if (train.BookedSeats(Seatcount)) {
                    Ticket ticket = new Ticket(Seatcount, train, user);
                    tickets.add(ticket);
                    return tickets;

                } else {
                    System.out.println("no enough Seats are avilable");
                    return null;
                }
            }


        }
        System.out.println("train id Not found");
        return null;
    }

        public List<Ticket> getTicketsByUser(User user){
            List<Ticket> res= new ArrayList<>();
            for(Ticket ticket: tickets){
                if(ticket.getUser().getUserName().equalsIgnoreCase(user.getUserName())){
                    res.add(ticket);
                }

            }
            return  res;

        }
        public boolean CancelTickets(int TicketId,User user){
            Iterator<Ticket> iterator=tickets.iterator();
            while(iterator.hasNext()){
                 Ticket ticket=iterator.next();
                 if(ticket.getTicketId()==TicketId&& ticket.getUser().getUserName().equalsIgnoreCase(user.getUserName())){
                     Train train=ticket.getTrain();
                     train.CancelSeats(ticket.getSeatBooked());
                     iterator.remove();
                     System.out.println("Ticket ID "+TicketId+"cancelled Sucesfully");
                     return true;
                 }
            }
           System.out.println("ticket ID not found or does not belong to current user");
            return false;

        }
        public void listOfAllTrain() {
            System.out.println("List of all Trains are Running On Routee");
            for (Train train : trains) {
                System.out.println(train);
            }
        }
    }

