public class PremiumPassenger extends Passenger {
    public PremiumPassenger(String name, int passengerNumber) {
        super(name, passengerNumber);
    }


    public boolean signUpForActivity(Destination d, Activity a) {
        if (a.getAvailableSpaces() > 0) {
            a.signUp(this);
            signedUpActivities.put(d, a);
            return true;
        }
        return false;
    }


    public void printDetails() {
        System.out.println("Premium Passenger: " + getName() + " (Free Activities)");
        super.printDetails();
    }
}