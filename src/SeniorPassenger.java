public class SeniorPassenger extends Passenger {
    private double balance;

    public SeniorPassenger(String name, int passengerNumber, double balance) {
        super(name, passengerNumber);
        this.balance = balance;
    }


    public boolean signUpForActivity(Destination d, Activity a) {
        double discounted = a.getCost() * 0.9;
        if (a.getAvailableSpaces() > 0 && balance >= discounted) {
            balance -= discounted;
            a.signUp(this);
            signedUpActivities.put(d, a);
            return true;
        }
        return false;
    }


    public void printDetails() {
        System.out.println("Senior Passenger: " + getName() + " | Balance: " + balance);
        super.printDetails();
    }
}