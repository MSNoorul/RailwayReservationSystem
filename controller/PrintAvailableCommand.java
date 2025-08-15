package trainReservation.controller;

import trainReservation.service.TicketService;

public class PrintAvailableCommand implements CommandHander {
    private final TicketService ticketService;

    public PrintAvailableCommand(TicketService service){
        ticketService = service;
    }

    public String help() {
        return new String("Usage : PRINT#AVAILABLE");
    }

    @Override
    public void execute(String[] args) {
        int availableConformend = ticketService.getTotalConfirmedTicketCount() - ticketService.getBooketTickets().size();
        System.out.println("Available Conformed Tickets : " + availableConformend );
        int availableRac = ticketService.getTotalRacTicketCount() - ticketService.getRacTickets().size();
        System.out.println("Available Rac Tickets : " + availableRac );
        int availableWaiting = ticketService.getTotalWaitingTicketCount() - ticketService.getWaitingTickets().size();
        System.out.println("Available Waiting Tickets : " + availableWaiting );

    }
}
