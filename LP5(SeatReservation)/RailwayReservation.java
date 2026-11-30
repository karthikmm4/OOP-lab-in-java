
import java.sql.SQLOutput;
import java.util.Scanner;


class SeatAlreadyBookedException extends Exception {

    SeatAlreadyBookedException(String message) {
        super(message);
    }
}


class Reservation {

    private boolean[] seats = new boolean[6];

    public void reserveSeat(int seatNumber)
            throws SeatAlreadyBookedException {

        if (seatNumber < 1 || seatNumber > 5) {
            throw new IllegalArgumentException(
                    "Invalid Seat Number! Enter between 1 and 5."
            );
        }

        if (seats[seatNumber]) {
            throw new SeatAlreadyBookedException(
                    "Seat Already Booked!"
            );
        }

        seats[seatNumber] = true;

        System.out.println("Seat " + seatNumber +
                " Reserved Successfully!");
    }
}


public class RailwayReservation {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Reservation r = new Reservation();

        int choice = 1;

        while (choice == 1) {

            try {

                System.out.print("\nEnter Seat Number (1-5): ");

                int seat = sc.nextInt();

                r.reserveSeat(seat);

            }

            catch (SeatAlreadyBookedException e) {

                System.out.println(e.getMessage());

            }

            catch (IllegalArgumentException e) {

                System.out.println(e.getMessage());

            }

            catch (java.util.InputMismatchException e) {

                System.out.println(
                        "Incorrect Input! Enter numbers only."
                );

                sc.nextLine();
            }

            finally {

                System.out.println(
                        "Reservation Transaction Completed."
                );

            }

            System.out.print("\nDo you want to continue? (1-Yes / 0-No): ");

            try {
                choice = sc.nextInt();
            }
            catch (java.util.InputMismatchException e) {
                System.out.println("Invalid choice.");
                sc.nextLine();
                choice = 0;
            }
        }

        System.out.println("Thank you for using Railway Reservation.");

        System.out.println("Karthik M M");
        System.out.println("1WN25CS105");

        sc.close();
    }
}
