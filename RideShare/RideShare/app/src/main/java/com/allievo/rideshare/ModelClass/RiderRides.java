package com.allievo.rideshare.ModelClass;

public class RiderRides {

    String id;
    String rid;
    String vehicle_type;
    String start;
    String end;
    String slat;
    String slon;
    String elat;
    String elon;
    String seats;
    String date_time;
    String route;

    public RiderRides(String id, String rid, String vehicle_type, String start, String end, String slat, String slon, String elat, String elon, String seats, String date_time, String route) {
        this.id = id;
        this.rid = rid;
        this.vehicle_type = vehicle_type;
        this.start = start;
        this.end = end;
        this.slat = slat;
        this.slon = slon;
        this.elat = elat;
        this.elon = elon;
        this.seats = seats;
        this.date_time = date_time;
        this.route = route;
    }

    public String getId() {
        return id;
    }

    public String getRid() {
        return rid;
    }

    public String getStart() {
        return start;
    }

    public String getEnd() {
        return end;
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

    public String getSeats() {
        return seats;
    }

    public String getDate_time() {
        return date_time;
    }

    public String getRoute() {
        return route;
    }

    public String getVehicle_type() {
        return vehicle_type;
    }
}
