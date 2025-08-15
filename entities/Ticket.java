package trainReservation.entities;

public class Ticket {
    private static int idCounder=1;
    private final int id;
    private BerthType allocatedBerth;
    private final Passenger passenger;

    public Ticket (Passenger passenger , BerthType berthType){
        this.id = idCounder++;
        this.allocatedBerth = berthType;
        this.passenger = passenger;
    }
    
    public int getId (){return this.id;}
    public Passenger getPassenger(){return this.passenger;}
    public BerthType getAllocatedBerth(){return this.allocatedBerth;}
    public void setAllocatedBerth(BerthType berth){ this.allocatedBerth = berth;}

    @Override 
    public String toString(){
        String berth = (allocatedBerth != null) ? allocatedBerth.toString() : "Not Allocated";
        return String.format("ID: %d | Name: %s | Age: %d | Gender: %c | Berth: %s", 
        id,passenger.getName(),passenger.getAge(),passenger.getGender(),berth);
    }
}