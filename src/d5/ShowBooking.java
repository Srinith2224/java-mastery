package d5;

public class ShowBooking {
    private final String movieName;
    private final int totalSeats;
    private int bookedSeats;

    public ShowBooking(String movieName, int totalSeats) {
        if (movieName == null || movieName.isBlank()) {
            throw new IllegalArgumentException("Movie name cannot be null or empty");
        }
        this.movieName = movieName;
        if (totalSeats < 1 || totalSeats > 300) {
            throw new IllegalArgumentException("Total seats are from 1 to 300 only");
        }
        this.totalSeats = totalSeats;
    }

    public int book(int seats) {
        if (seats > getAvailableSeats()) {
            throw new IllegalArgumentException("Requested " + seats +", only "+ getAvailableSeats()+" available");
        }
        if(seats < 1){
            throw new IllegalArgumentException("Requested " + seats +" booking seats cannot be less than 1");
        }
        this.bookedSeats =this.bookedSeats + seats;
        return bookedSeats;
    }

    public int cancel(int cancelledSeats) {
        if(cancelledSeats > bookedSeats){
            throw new IllegalArgumentException("Requested " + cancelledSeats +" but only " + bookedSeats + " booked");
        }
        if(cancelledSeats < 1){
            throw new IllegalArgumentException("Requested " + cancelledSeats +" cancelling seats cannot be less than 1");
        }
        this.bookedSeats = this.bookedSeats - cancelledSeats;
        return bookedSeats;
    }

    public int getAvailableSeats() {
        return totalSeats - bookedSeats;
    }

    public static void main(String[] args){
        ShowBooking s = new ShowBooking("Dune", 10);
        System.out.println(s.getAvailableSeats());      // predict:10
        System.out.println(s.book(4));                  // predict:4
        System.out.println(s.book(3));                  // predict:7
        System.out.println(s.cancel(2));                // predict:5
        System.out.println(s.getAvailableSeats());      // predict:5

        //blank name,
        //ShowBooking s1 = new ShowBooking(" ", 10);
//        0 seats,
        //ShowBooking s1 = new ShowBooking("dune3", 0);
//            301 seats,
        //ShowBooking s1 = new ShowBooking("dune3", 301);
//                book more than available,
        //s.book(6);
//                book 0,
        //s.book(0);
//                cancel more than booked,
        //s.cancel(8);
//                cancel 0.
        s.cancel(0);


    }

}
