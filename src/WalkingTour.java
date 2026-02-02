public class WalkingTour extends Activity {
    private double distance;

    public WalkingTour(String name, String description, double cost, int capacity, double distance) {
        super(name, description, cost, capacity);
        this.distance = distance;
    }


    public void printDetails() {
        super.printDetails();
        System.out.println("Distance: " + distance + " km");
    }
}