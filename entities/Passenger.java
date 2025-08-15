package trainReservation.entities;
public class Passenger {
    private final String name;
    private final int age;
    private final char gender;
    private final BerthType berthPref;

    public Passenger(String name,int age,char gender,BerthType berthPref){
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.berthPref = berthPref;
    }

    public String getName(){return this.name;}
    public int getAge(){return this.age;}
    public char getGender(){return this.gender;}
    public BerthType getBerthPref(){return this.berthPref;}
    
}
