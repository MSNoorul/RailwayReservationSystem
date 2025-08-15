package trainReservation.controller;

import trainReservation.entities.BerthType;
import trainReservation.entities.Passenger;
import trainReservation.service.TicketService;

public class BookCommand implements CommandHander {
    private final TicketService ticketService;

    public BookCommand(TicketService service) {
        this.ticketService = service;
    }

    public String help() {
        return new String("Usage : BOOK <Name> <Age> <Gender(M/F> <BerthPrefrence(LB/MB/UB))");
    }

    @Override
    public void execute(String[] args) {
        // TODO Auto-generated method stub
        if (args.length < 4) {
            System.out.println("Usage : BOOK <Name> <Age> <Gender(M/F> <BerthPrefrence(LB/MB/UB))");
            return;
        }

        try {
            Passenger p = new Passenger(
                    args[0],
                    Integer.parseInt(args[1]),
                    args[2].toUpperCase().charAt(0),
                    BerthType.valueOf(args[3].toUpperCase()));
            System.out.println(ticketService.BookTicket(p));

        } catch (IllegalArgumentException e) {
            System.out.println("Invaild berth or gender");

        }
    }

}
