import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class BookingService {

    private final List<Train> trainList = new ArrayList<>();

    private final List<Ticket> ticketList = new ArrayList<>();

    public BookingService() {
        trainList.add(new Train(1001, "Rajdhani Express", " Delhi", " Nagpur", 100));
        trainList.add(new Train(1002, "Mahanagari Express", " Delhi", " Banaras", 100));
        trainList.add(new Train(1003, "Shatabdi Express", " Agra", " Sikkim", 100));
        trainList.add(new Train(1004, "douruntoExpress", " Lucknow", " manali", 100));
        trainList.add(new Train(1005, "Amarnath Express", " Delhi", " tamilnadu", 100));
        trainList.add(new Train(1006, "Tezas Express", " Prayagraj", " mumbai", 100));
    }

    public List<Train> searchTrain(String source, String destination) {

        List<Train> res = new ArrayList<>();
        for (Train train : trainList) {
            if (train.getSource().equalsIgnoreCase(source) && train.getDestination().equalsIgnoreCase(destination)
            ) {
                res.add(train);
            }
        }
        return res;
    }

    public Ticket bookTicket(User user, int trainId, int seatCount) {
        for (Train train : trainList) {
            if (train.getTrainId() == trainId) {
                if (train.bookSeats(seatCount)) {

                    Ticket ticket = new Ticket(user, train, seatCount);
                    ticketList.add(ticket);
                    return ticket;
                } else {
                    System.out.println("not enough seats");

                    return null;
                }
            }
        }

        System.out.println("Train iD not found");
        return null;
    }


    public List<Ticket> getTicketByUser(User user){

        List<Ticket> res = new ArrayList<>();
        for(Ticket ticket:ticketList){

            if(ticket.getUser().getUsername().equalsIgnoreCase(user.getUsername())){
                res.add(ticket);
            }
        }

        return res;
    }

     public boolean cancelTicket(int ticketID, User user){

         Iterator<Ticket> iterator=ticketList.listIterator();
         while(iterator.hasNext()){

             Ticket ticket=iterator.next();
             if(ticket.getTicketId()==ticketID && ticket.getUser().getUsername().equalsIgnoreCase(user.getUsername())){
                 Train train =ticket.getTrain();
                 train.cancelSeats(ticket.getSeatBooked());
                 iterator.remove();
                 System.out.println("Ticket" +ticketID+ "cancelled successfully");
                 return  true;
             }
         }

         System.out.println("Ticket not found or doesn't belongs to current user");
         return  false;
     }

     public void ListAllTrains()
     {
         System.out.println("list of all trains");
         for(Train train:trainList){
             System.out.println(train);
         }
     }


}
