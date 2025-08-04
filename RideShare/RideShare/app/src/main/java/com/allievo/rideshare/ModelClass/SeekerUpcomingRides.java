package com.allievo.rideshare.ModelClass;

public class SeekerUpcomingRides {

    String id;
    String ride_id;
    String rider_id;
    String seeker_id;
    String rider_name;
    String rider_phone;
    String from_loc;
    String to_loc;
    String slat;
    String slon;
    String elat;
    String elon;
    String date_time;
    String route;
    String price;


    public SeekerUpcomingRides(String id, String ride_id, String rider_id, String seeker_id, String rider_name, String rider_phone, String from_loc, String to_loc, String slat, String slon, String elat, String elon, String date_time, String route, String price) {
        this.id = id;
        this.ride_id = ride_id;
        this.rider_id = rider_id;
        this.seeker_id = seeker_id;
        this.rider_name = rider_name;
        this.rider_phone = rider_phone;
        this.from_loc = from_loc;
        this.to_loc = to_loc;
        this.slat = slat;
        this.slon = slon;
        this.elat = elat;
        this.elon = elon;
        this.date_time = date_time;
        this.route = route;
        this.price = price;
    }

    public String getId() {
        return id;
    }

    public String getRide_id() {
        return ride_id;
    }

    public String getRider_id() {
        return rider_id;
    }

    public String getSeeker_id() {
        return seeker_id;
    }

    public String getFrom_loc() {
        return from_loc;
    }

    public String getTo_loc() {
        return to_loc;
    }

    public String getSlat() {
        return slat;
    }

    public String getSlon() {
        return slon;
    }

    public String getElat() {
        return elat;
    }

    public String getElon() {
        return elon;
    }

    public String getDate_time() {
        return date_time;
    }

    public String getRoute() {
        return route;
    }

    public String getRider_name() {
        return rider_name;
    }

    public String getRider_phone() {
        return rider_phone;
    }

    public String getPrice() {
        return price;
    }
}
