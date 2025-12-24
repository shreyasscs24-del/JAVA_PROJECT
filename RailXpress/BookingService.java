package RailXpress;

class BookingService {

    void bookSeats(Coach coach, int[] seatNos, String[] names) {

        try {
            System.out.println("Booking in progress...");
            Thread.sleep(500); // simple thread usage
        } catch (InterruptedException e) {
            System.out.println("Thread interrupted");
        }

        // check availability
        for (int seatNo : seatNos) {
            if (!coach.seats[seatNo - 1].isAvailable()) {
                System.out.println("Seat " + seatNo + " already booked!");
                return;
            }
        }

        // book seats
        for (int i = 0; i < seatNos.length; i++) {
            coach.seats[seatNos[i] - 1].passengerName = names[i];
            System.out.println("Seat " + seatNos[i] +
                    " booked for " + names[i]);
        }
    }

    void cancelSeat(Coach coach, int seatNo) {
        Seat seat = coach.seats[seatNo - 1];

        if (seat.isAvailable()) {
            System.out.println("Seat not booked!");
        } else {
            System.out.println("Seat " + seatNo +
                    " cancelled (Passenger: " + seat.passengerName + ")");
            seat.passengerName = null;
        }
    }
}
