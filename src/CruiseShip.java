import java.util.ArrayList;

public class CruiseShip {
    private String name;
    private int passengerCapacity;
    private ArrayList<Destination> destinations;
    private ArrayList<Passenger> passengers;

    public CruiseShip(String name, int passengerCapacity) {
        this.name = name;
        this.passengerCapacity = passengerCapacity;
        this.destinations = new ArrayList<>();
        this.passengers = new ArrayList<>();
    }

    public void addDestination(Destination d) { destinations.add(d); }
    public void addPassenger(Passenger p) {
        if (passengers.size() < passengerCapacity) {
            passengers.add(p);
        } else {
            System.out.println("Ship is at full capacity.");
        }
    }

    public void printItinerary() {
        System.out.println("Cruise Ship: " + name);
        for (Destination d : destinations) {
            System.out.println("Destination: " + d.getName());
            d.printActivities();
        }
    }

    public void printPassengerList() {
        System.out.println("Cruise Ship: " + name);
        System.out.println("Capacity: " + passengerCapacity);
        System.out.println("Current Passengers: " + passengers.size());
        for (Passenger p : passengers) {
            System.out.println(p.getPassengerNumber() + " - " + p.getName());
        }
    }

    public ArrayList<Destination> getDestinations() { return destinations; }
}