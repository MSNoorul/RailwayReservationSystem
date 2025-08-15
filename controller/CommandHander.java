package trainReservation.controller;

public interface CommandHander {
    void execute(String[] args);
    String help();
}


