package trainReservation.service;

import java.util.*;
import trainReservation.entities.Ticket;
import trainReservation.entities.BerthType;
import trainReservation.entities.Passenger;

public class TicketService {
    private final int TOTAL_CONFIRMED = 3;
    private final int TOTAL_RAC = 1;
    private final int TOTAL_WAITING = 1;

    private final List<Ticket> BooketTickets = new ArrayList<>();
    private final Queue<Ticket> Rac = new LinkedList<>();
    private final Queue<Ticket> Waiting = new LinkedList<>();
    private final List<BerthType> AvailableBerth = new ArrayList<>();
    private final BerthAllocatoinStrategy allocatoinStrategy;

    public TicketService(BerthAllocatoinStrategy allocatoinStrategy) {
        this.allocatoinStrategy = allocatoinStrategy;
        int n = TOTAL_CONFIRMED/3; // sepate this to three

        for(int i=0;i<n;i++) AvailableBerth.add(BerthType.LB);
        for(int i=0;i<n;i++) AvailableBerth.add(BerthType.MB);
        for(int i=0;i<n;i++) AvailableBerth.add(BerthType.UB);
        
        for(int i=0;i<TOTAL_CONFIRMED%3;i++) AvailableBerth.add(BerthType.UB);
    }

    public String BookTicket(Passenger passenger){
        if(BooketTickets.size() < TOTAL_CONFIRMED){
            BerthType allocatedBerth = allocatoinStrategy.allocate(passenger, AvailableBerth);
            Ticket newTicket = new Ticket(passenger,allocatedBerth);
            BooketTickets.add(newTicket);
            return "Ticket Booked : " + newTicket;

        }
        else if(Rac.size() < TOTAL_RAC){
            Ticket newTicket = new Ticket(passenger, null);
            Rac.add(newTicket);
            return "Ticket in Rac : " + newTicket;

        }
        else if(Waiting.size() < TOTAL_WAITING){
            Ticket newTicket = new Ticket(passenger, null);
            Waiting.add(newTicket);
            return "Ticket in Waiting List : " + newTicket;
        }
        else {
            return "Ticket Not Available";
        }
    }

    public String CancelTicket(int ticketId){
        Ticket ticketToCancel = BooketTickets.stream()
        .filter(t -> t.getId() == ticketId).findFirst().orElse(null);

        if(ticketToCancel == null){
            return "Ticket Not Found";
        }
        
        BooketTickets.remove(ticketToCancel);
        AvailableBerth.add(ticketToCancel.getAllocatedBerth());

        StringBuilder result = new StringBuilder("Ticket Cancel SuccessFully : ")
        .append(ticketToCancel.getId());

        if(!Rac.isEmpty()){
            Ticket racTicket = Rac.poll();
            BerthType allocatedBerth = allocatoinStrategy.allocate(racTicket.getPassenger(), AvailableBerth);
            racTicket.setAllocatedBerth(allocatedBerth);
            BooketTickets.add(racTicket);
            result.append("\n Ticket Confirmed for Rac : ")
            .append(racTicket);

            if(!Waiting.isEmpty()){
                Ticket waitingTicket = Waiting.poll();
                Rac.add(waitingTicket);
                result.append("\n Waiting List Ticket Id ")
                .append(waitingTicket.getId())
                .append(" moved to RAC");
            }
        }

        return result.toString();
    }

    public List<Ticket> getBooketTickets(){return this.BooketTickets;}
    public Queue<Ticket> getRacTickets(){return this.Rac;}
    public Queue<Ticket> getWaitingTickets(){return this.Waiting;}

    public int getTotalConfirmedTicketCount(){return this.TOTAL_CONFIRMED;}
    public int getTotalRacTicketCount(){return this.TOTAL_RAC;}
    public int getTotalWaitingTicketCount(){return this.TOTAL_WAITING;}
   
}
