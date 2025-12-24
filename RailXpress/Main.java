package RailXpress;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ACCoach acCoach = new ACCoach();
        FirstClassCoach fcCoach = new FirstClassCoach();
        BookingService service = new BookingService();

        // 🔹 Show seat availability at the start
        System.out.println("\n===============================");
System.out.println("   INITIAL SEAT AVAILABILITY");
System.out.println("===============================\n");

acCoach.displaySeats();

System.out.println("\n-------------------------------\n");

fcCoach.displaySeats();

System.out.println("\n");   
 // space before menu

        // 🔹 Menu-driven program
        while (true) {
            System.out.println("1. Book Seats");
            System.out.println("2. Cancel Seat");
            System.out.println("3. Show Seats");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            Coach selectedCoach = null;

            if (choice != 4) {
                System.out.println("\nSelect Coach:");
                System.out.println("1. AC");
                System.out.println("2. First Class");
                System.out.print("Enter coach choice: ");
                int c = sc.nextInt();
                selectedCoach = (c == 1) ? acCoach : fcCoach;
            }

            switch (choice) {

                case 1:
                    System.out.print("\nHow many seats to book: ");
                    int n = sc.nextInt();

                    int[] seatNos = new int[n];
                    String[] names = new String[n];

                    for (int i = 0; i < n; i++) {
                        System.out.print("Enter seat number: ");
                        seatNos[i] = sc.nextInt();
                        sc.nextLine(); // consume newline
                        System.out.print("Enter passenger name: ");
                        names[i] = sc.nextLine();
                    }

                    service.bookSeats(selectedCoach, seatNos, names);
                    break;

                case 2:
                    System.out.print("\nEnter seat number to cancel: ");
                    int seatNo = sc.nextInt();
                    service.cancelSeat(selectedCoach, seatNo);
                    break;

                case 3:
                    System.out.println();
                    selectedCoach.displaySeats();
                    break;

                case 4:
                    System.out.println("\nThank you!");
                    return;

                default:
                    System.out.println("\nInvalid choice");
            }

            System.out.println(); // space after each operation
        }
    }
}
