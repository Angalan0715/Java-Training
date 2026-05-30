import java.util.Scanner;

class Question29 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int seats = 5;

        while(seats > 0) {

            sc.nextLine();

            seats--;

            System.out.println("Seat Booked");
            System.out.println("Remaining Seats: " + seats);
        }

        System.out.println("Booking Closed");
    }
}