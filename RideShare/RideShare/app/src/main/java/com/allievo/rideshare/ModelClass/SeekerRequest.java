package com.allievo.rideshare.ModelClass;

public class SeekerRequest {

    String id;
    String ride_id;
    String rider_id;
    String seeker_id;
    String start_location;
    String end_location;
    String slat;
    String slon;
    String elat;
    String elon;
    String date_time;
    String status;
    String polyline;
    String price;

    public SeekerRequest(String id, String ride_id, String rider_id, String seeker_id, String start_location, String end_location, String slat, String slon, String elat, String elon, String date_time, String status, String polyline, String price) {
        this.id = id;
        this.ride_id = ride_id;
        this.rider_id = rider_id;
        this.seeker_id = seeker_id;
        this.start_location = start_location;
        this.end_location = end_location;
        this.slat = slat;
        this.slon = slon;
        this.elat = elat;
        this.elon = elon;
        this.date_time = date_time;
        this.status = status;
        this.polyline = polyline;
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

    public String getStart_location() {
        return start_location;
    }

    public String getEnd_location() {
        return end_location;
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

    public String getStatus() {
        return status;
    }

    public String getPolyline() {
        return polyline;
    }

    public String getPrice() {
        return price;
    }
}
