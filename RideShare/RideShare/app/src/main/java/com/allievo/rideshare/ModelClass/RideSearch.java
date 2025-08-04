package com.allievo.rideshare.ModelClass;

public class RideSearch {

    String id;
    String from_loc;
    String to_loc;
    String date_time;
    String seats;

    public RideSearch(String id, String from_loc, String to_loc, String date_time, String seats) {
        this.id = id;
        this.from_loc = from_loc;
        this.to_loc = to_loc;
        this.date_time = date_time;
        this.seats = seats;
    }

    public String getId() {
        return id;
    }

    public String getFrom_loc() {
        return from_loc;
    }

    public String getTo_loc() {
        return to_loc;
    }

    public String getDate_time() {
        return date_time;
    }

    public String getSeats() {
        return seats;
    }

}
