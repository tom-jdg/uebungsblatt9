package h2;

public class H2_main {
    public static void main(String[] args) {
        Bus bus = new Bus();
        Passenger p1 = new Passenger("Anna", 2, true);
        Passenger p2 = new Passenger("Ben", 5, false);
        
        bus.enterBus(p1);
        bus.enterBus(p2);
        
        bus.nextStop();
        
        System.out.println(bus.findPassengersWithoutTickets().size());
    }
}