
class BusReservation {
    int availableSeats = 1;

    // Without synchronization
    void bookSeatWithoutSync(String customerName) {
        System.out.println(customerName + " is trying to book a seat");

        if (availableSeats > 0) {
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                System.out.println(e);
            }

            availableSeats--;
            System.out.println(customerName + " successfully booked the seat");
        } else {
            System.out.println(customerName + " failed to book. Seat not available");
        }
    }

    // With synchronization
    synchronized void bookSeatWithSync(String customerName) {
        System.out.println(customerName + " is trying to book a seat");

        if (availableSeats > 0) {
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                System.out.println(e);
            }

            availableSeats--;
            System.out.println(customerName + " successfully booked the seat");
        } else {
            System.out.println(customerName + " failed to book. Seat not available");
        }
    }
}

class Customer extends Thread {
    BusReservation bus;
    String customerName;
    boolean useSync;

    Customer(BusReservation bus, String name, boolean useSync) {
        this.bus = bus;
        this.customerName = name;
        this.useSync = useSync;
    }

    public void run() {
        if (useSync) {
            bus.bookSeatWithSync(customerName);
        } else {
            bus.bookSeatWithoutSync(customerName);
        }
    }
}

public class BusReservationDemo {
    public static void main(String[] args) throws InterruptedException {

        System.out.println("WITHOUT SYNCHRONIZATION");

        BusReservation bus1 = new BusReservation();

        Customer c1 = new Customer(bus1, "Customer 1", false);
        Customer c2 = new Customer(bus1, "Customer 2", false);

        c1.start();
        c2.start();

        c1.join();
        c2.join();

        System.out.println("\nWITH SYNCHRONIZATION");

        BusReservation bus2 = new BusReservation();

        Customer c3 = new Customer(bus2, "Customer 1", true);
        Customer c4 = new Customer(bus2, "Customer 2", true);

        c3.start();
        c4.start();

        c3.join();
        c4.join();

        System.out.println("Karthik M M");
        System.out.println("1WN25CS105");
    }
}
