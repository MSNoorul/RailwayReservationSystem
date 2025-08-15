package trainReservation.service;

import java.util.List;

import trainReservation.entities.BerthType;
import trainReservation.entities.Passenger;

public class DefaultAllocationStrategy implements BerthAllocatoinStrategy{
    @Override
    public BerthType allocate(Passenger passenger, List<BerthType> availableBerth) {
        BerthType alloBerthType = null;
        if(passenger.getAge() > 60 || passenger.getGender() == 'F' && availableBerth.contains(BerthType.LB)){
            alloBerthType =  BerthType.LB;
        }
        else if(availableBerth.contains(passenger.getBerthPref())){
            alloBerthType =  passenger.getBerthPref();
        }
        else alloBerthType = availableBerth.get(0);

        if(alloBerthType !=null) availableBerth.remove(alloBerthType);
        return alloBerthType;
    }
    
}
