package trainReservation.controller;

import trainReservation.entities.BerthType;
import trainReservation.entities.Passenger;
import trainReservation.service.TicketService;

public class CancelCommand implements CommandHander{
    private final TicketService ticketService;

    public CancelCommand(TicketService service){
        this.ticketService = service;
    }

    public String help() {
        return new String("Usage : CANCEL <TicketID>");
    }

    @Override
    public void execute(String[] args) {
        // TODO Auto-generated method stub
        if(args.length < 1){
            System.out.println("Usage : CANCEL <TicketID>");
            return;
        }
        int id;

        try {
             id = Integer.parseInt(args[0]);
        } catch (NumberFormatException e) {
            System.out.println("Invalid Ticket ID. Please provide a valid integer ID.");
            return;
        }

        System.out.println(ticketService.CancelTicket(id));

        
    }
    
}
