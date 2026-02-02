public class StandardPassenger extends Passenger {
    private double balance;

    public StandardPassenger(String name, int passengerNumber, double balance) {
        super(name, passengerNumber);
        this.balance = balance;
    }


    public boolean signUpForActivity(Destination d, Activity a) {
        if (a.getAvailableSpaces() > 0 && balance >= a.getCost()) {
            balance -= a.getCost();
            a.signUp(this);
            signedUpActivities.put(d, a);
            return true;
        }
        return false;
    }

    public void printDetails() {
        System.out.println("Standard Passenger: " + getName() + " | Balance: " + balance);
        super.printDetails();
    }
}