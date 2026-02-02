import java.util.ArrayList;
import java.util.List;

public class Destination {
    private String name;
    private ArrayList<Activity> activities;

    public Destination(String name) {
        this.name = name;
        this.activities = new ArrayList<>();
    }

    public void addActivity(Activity a) { activities.add(a); }

    public void printActivities() {
        for (Activity a : activities) {
            a.printDetails();
        }
    }

    public String getName() { return name; }
    public ArrayList<Activity> getActivities() { return activities; }
}