package trainReservation.controller;

import trainReservation.service.TicketService;

public class PrintBookedCommand implements CommandHander {
    private final TicketService ticketService;

    public PrintBookedCommand(TicketService service){
        ticketService = service;
    }
    @Override
    public String help() {
        return new String("Usage : PRINT#BOOKED");
    }

    @Override
    public void execute(String[] args) {
        System.out.println("--- Confirmed Tickets ---" );
        ticketService.getBooketTickets().forEach(System.out::println);
        System.out.println("--- Rac Tickets ---" );
        ticketService.getRacTickets().forEach(System.out::println);
        System.out.println("--- Waiting Tickets ---" );
        ticketService.getWaitingTickets().forEach(System.out::println);
    }
}
