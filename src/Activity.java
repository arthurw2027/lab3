import java.util.ArrayList;

public abstract class Activity {
    private String name;
    private String description;
    private double cost;
    private int capacity;
    private ArrayList<Passenger> passengers;

    public Activity(String name, String description, double cost, int capacity) {
        this.name = name;
        this.description = description;
        this.cost = cost;
        this.capacity = capacity;
        this.passengers = new ArrayList<>();
    }

    public boolean signUp(Passenger p) {
        if (passengers.size() < capacity) {
            passengers.add(p);
            return true;
        }
        return false;
    }

    public int getAvailableSpaces() {
        return capacity - passengers.size();
    }

    public double getCost() { return cost; }
    public String getName() { return name; }

    public void printDetails() {
        System.out.println("Activity: " + name + " | Cost: " + cost +
                " | Capacity: " + capacity +
                " | Available: " + getAvailableSpaces());
    }
}