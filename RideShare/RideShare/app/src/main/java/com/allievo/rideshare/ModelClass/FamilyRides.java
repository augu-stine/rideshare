package com.allievo.rideshare.ModelClass;

public class FamilyRides {

    String id;
    String vehicle;
    String from_location;
    String to_location;
    String slat;
    String slon;
    String elat;
    String elon;
    String route;
    String dateTime;
    String price;

    public FamilyRides(String id, String vehicle, String from_location, String to_location, String slat, String slon, String elat, String elon, String route, String dateTime, String price) {
        this.id = id;
        this.vehicle = vehicle;
        this.from_location = from_location;
        this.to_location = to_location;
        this.slat = slat;
        this.slon = slon;
        this.elat = elat;
        this.elon = elon;
        this.route = route;
        this.dateTime = dateTime;
        this.price = price;
    }

    public String getId() {
        return id;
    }

    public String getVehicle() {
        return vehicle;
    }

    public String getFrom_location() {
        return from_location;
    }

    public String getTo_location() {
        return to_location;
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

    public String getRoute() {
        return route;
    }

    public String getDateTime() {
        return dateTime;
    }

    public String getPrice() {
        return price;
    }
}
