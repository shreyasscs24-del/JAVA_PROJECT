package RailXpress;

abstract class Coach {
    static final int TOTAL_SEATS = 10;
    Seat[] seats = new Seat[TOTAL_SEATS];

    Coach() {
        for (int i = 0; i < TOTAL_SEATS; i++) {
            seats[i] = new Seat(i + 1);
        }
    }

    abstract void displaySeats();
}
