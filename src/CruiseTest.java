public class CruiseTest {
    public static void main(String[] args) {
        CruiseShip ship = new CruiseShip("Ocean Explorer", 3);
        Destination d1 = new Destination("Bahamas");

        Activity beachTour = new WalkingTour("Beach Walk", "Walk along the coast", 50, 5, 2.5);
        TheatreShow theatre = new TheatreShow("Evening Show", "Live music", 100, 10);
        theatre.addStar(new Star("Liam", "Singer"));
        theatre.addStar(new Star("Eva", "Dancer"));

        d1.addActivity(beachTour);
        d1.addActivity(theatre);
        ship.addDestination(d1);

        Passenger p1 = new StandardPassenger("Alice", 1, 200);
        Passenger p2 = new SeniorPassenger("Bob", 2, 150);
        Passenger p3 = new PremiumPassenger("Charlie", 3);

        ship.addPassenger(p1);
        ship.addPassenger(p2);
        ship.addPassenger(p3);

        p1.signUpForActivity(d1, beachTour);
        p2.signUpForActivity(d1, theatre);
        p3.signUpForActivity(d1, theatre);

        System.out.println("\n--- Itinerary ---");
        ship.printItinerary();

        System.out.println("\n--- Passenger List ---");
        ship.printPassengerList();

        System.out.println("\n--- Individual Details ---");
        p1.printDetails();
        p2.printDetails();
        p3.printDetails();
    }
}