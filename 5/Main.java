
import java.util.*;

class SeatAlreadyBookedException extends Exception {
    SeatAlreadyBookedException(String s) {
        super(s);
    }
}

class Reservation {
    boolean[] seats = new boolean[5];

    void reserve(int n) throws SeatAlreadyBookedException {
        if(n<1 || n>5)
            throw new IllegalArgumentException("Invalid seat!");
        if(seats[n-1])
            throw new SeatAlreadyBookedException("Already booked!");
        seats[n-1] = true;
        System.out.println("Seat reserved!");
    }
}

public class Main {
    public static void main(String[] args) {
        Reservation r = new Reservation();
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter seat: ");
            r.reserve(sc.nextInt());
        }
        catch(InputMismatchException e) {
            System.out.println("Incorrect input!");
        }
        catch(IllegalArgumentException | SeatAlreadyBookedException e) {
            System.out.println(e.getMessage());
        }
        finally {
            System.out.println("Transaction completed!");
        }
    }
}
