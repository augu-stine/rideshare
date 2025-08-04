package com.allievo.rideshare.ModelClass;

public class RiderRequests {

    String id;
    String seeker_id;
    String ride_id;
    String start_point;
    String end_point;
    String slat;
    String slng;
    String elat;
    String elng;
    String date_time;
    String status;
    String route;
    String price;

    public RiderRequests(String id, String seeker_id, String ride_id, String start_point, String end_point, String slat, String slng, String elat, String elng, String date_time, String status, String route, String price) {
        this.id = id;
        this.seeker_id = seeker_id;
        this.ride_id = ride_id;
        this.start_point = start_point;
        this.end_point = end_point;
        this.slat = slat;
        this.slng = slng;
        this.elat = elat;
        this.elng = elng;
        this.date_time = date_time;
        this.status = status;
        this.route = route;
        this.price = price;
    }

    public String getId() {
        return id;
    }

    public String getSeeker_id() {
        return seeker_id;
    }

    public String getRide_id() {
        return ride_id;
    }

    public String getStart_point() {
        return start_point;
    }

    public String getEnd_point() {
        return end_point;
    }

    public String getSlat() {
        return slat;
    }

    public String getSlng() {
        return slng;
    }

    public String getElat() {
        return elat;
    }

    public String getElng() {
        return elng;
    }

    public String getDate_time() {
        return date_time;
    }

    public String getStatus() {
        return status;
    }

    public String getRoute() {
        return route;
    }

    public String getPrice() {
        return price;
    }
}
