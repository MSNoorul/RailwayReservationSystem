package trainReservation.service;
import java.util.*;
import trainReservation.entities.BerthType;
import trainReservation.entities.Passenger;

public interface BerthAllocatoinStrategy {
    BerthType allocate(Passenger passenger,List<BerthType> availableBerth);
} 


