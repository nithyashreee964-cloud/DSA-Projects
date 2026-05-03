class Ride {
    int rideId;
    String pickup;
    String drop;
    double fare;

    Ride(int rideId, String pickup, String drop, double fare) {
        this.rideId = rideId;
        this.pickup = pickup;
        this.drop = drop;
        this.fare = fare;
    }
}

class Node {
    Ride data;
    Node next;

    Node(Ride data) {
        this.data = data;
        this.next = null;
    }
}

class RideHistory {
    Node head;

    // Add ride at end
    void addRide(Ride r) {
        Node newNode = new Node(r);

        if (head == null) {
            head = newNode;
            return;
        }

        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = newNode;
    }

    // Delete last ride
    void deleteLastRide() {
        if (head == null) {
            System.out.println("No rides to delete.");
            return;
        }

        if (head.next == null) {
            head = null;
            System.out.println("Last ride deleted.");
            return;
        }

        Node temp = head;
        while (temp.next.next != null) {
            temp = temp.next;
        }

        temp.next = null;
        System.out.println("Last ride deleted.");
    }

    // Display all rides
    void displayRides() {
        if (head == null) {
            System.out.println("No rides available.");
            return;
        }

        Node temp = head;
        while (temp != null) {
            System.out.println(
                "Ride ID: " + temp.data.rideId +
                " | " + temp.data.pickup +
                " -> " + temp.data.drop +
                " | Fare: ₹" + temp.data.fare
            );
            temp = temp.next;
        }
    }

    // Search ride by location
    void searchRide(String location) {
        Node temp = head;
        boolean found = false;

        while (temp != null) {
            if (temp.data.pickup.equalsIgnoreCase(location) ||
                temp.data.drop.equalsIgnoreCase(location)) {

                System.out.println(
                    "Found Ride → ID: " + temp.data.rideId +
                    " (" + temp.data.pickup +
                    " -> " + temp.data.drop + ")"
                );
                found = true;
            }
            temp = temp.next;
        }

        if (!found) {
            System.out.println("No ride found for location: " + location);
        }
    }

    // Reverse ride history
    void reverseHistory() {
        Node prev = null;
        Node curr = head;
        Node next;

        while (curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        head = prev;
        System.out.println("Ride history reversed.");
    }
}

public class Main {
    public static void main(String[] args) {

        RideHistory system = new RideHistory();
        RideHistory history = new RideHistory();

        // Adding sample rides
        history.addRide(new Ride(1, "Bangalore", "Chennai", 1200));
        history.addRide(new Ride(2, "Mysore", "Bangalore", 800));
        history.addRide(new Ride(3, "Delhi", "Agra", 1500));

        System.out.println("All Rides:");
        history.displayRides();

        System.out.println("\nSearch for Bangalore:");
        history.searchRide("Bangalore");

        System.out.println("\nDeleting last ride:");
        history.deleteLastRide();
        history.displayRides();

        System.out.println("\nReversing history:");
        history.reverseHistory();
        history.displayRides();
    }
}
