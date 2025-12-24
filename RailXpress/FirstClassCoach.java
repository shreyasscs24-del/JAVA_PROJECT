package RailXpress;

class FirstClassCoach extends Coach {

    void displaySeats() {
        System.out.println("\n--- FIRST CLASS COACH ---");
        printSeats();
    }

    void printSeats() {
        for (int i = 0; i < seats.length; i++) {
            if (seats[i].isAvailable())
                System.out.printf("%02d ", seats[i].seatNo);
            else
                System.out.print("XX ");

            if ((i + 1) % 2 == 0) System.out.print("   ");
            if ((i + 1) % 4 == 0) System.out.println();
        }
    }
}
