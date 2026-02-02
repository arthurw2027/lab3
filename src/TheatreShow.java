import java.util.ArrayList;

public class TheatreShow extends Activity {
    private ArrayList<Star> stars;

    public TheatreShow(String name, String description, double cost, int capacity) {
        super(name, description, cost, capacity);
        this.stars = new ArrayList<>();
    }

    public void addStar(Star s) { stars.add(s); }


    public void printDetails() {
        super.printDetails();
        System.out.println("Stars:");
        for (Star s : stars) {
            System.out.println("  " + s);
        }
    }
}