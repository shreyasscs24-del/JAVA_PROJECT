package RailXpress;

class Seat {
    final int seatNo;
    String passengerName;

    Seat(int seatNo) {
        this.seatNo = seatNo;
        passengerName = null;
    }

    boolean isAvailable() {
        return passengerName == null;
    }
}
