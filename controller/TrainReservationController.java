package trainReservation.controller;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;
import trainReservation.service.DefaultAllocationStrategy;
import trainReservation.service.TicketService;

public class TrainReservationController {
    public static void main(String[] args)  {
        TicketService ticketService = new TicketService(new DefaultAllocationStrategy());
        Map<String, CommandHander> commandMap = new HashMap<>();
        commandMap.put("BOOK", new BookCommand(ticketService));
        commandMap.put("CANCEL", new CancelCommand(ticketService));
        commandMap.put("PRINT#AVAILABLE",new PrintAvailableCommand(ticketService));
        commandMap.put("PRINT#BOOKED", new PrintBookedCommand(ticketService));

        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        WelcomeUser(commandMap);
        String input = "";

        while (!input.equalsIgnoreCase("EXIT")) {
            try {
                input = reader.readLine();
                String[] argsArray = input.split("\\s+");
                if (argsArray.length > 0) {

                    String command = argsArray[0].toUpperCase();
                    String[] cmdArgs = Arrays.copyOfRange(argsArray, 1, argsArray.length);

                    CommandHander commandHandler = commandMap.get(command);

                    if (commandHandler != null) {
                        commandHandler.execute(cmdArgs);
                    } else {
                        System.out.println("Invalid Command: " + command);
                    }
                }
            } catch (IOException e) {
                System.out.println("Error reading input: " + e.getMessage());
            }
        }
        
    }

    public static void WelcomeUser(Map<String, CommandHander> commandMap ) {
        System.out.println("Welcome to Train Reservation System");
        System.out.println("Available Commands:");
        System.out.println("--------------------------------------------------");
        int count = 0;
        for (Map.Entry<String, CommandHander> map : commandMap.entrySet()) {
            System.out.println(++count + ". " + "Command : " + map.getKey());
            System.out.println("   " +map.getValue().help());
            System.out.println("   " + "---------------------------------");
        }
        System.out.println(++count + ". " + "Command : EXIT");
    }

}
