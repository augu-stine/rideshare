package com.allievo.rideshare.ModelClass;

public class Companion {

    String id;
    String ride_id;
    String rider_id;
    String seeker_id;
    String seeker_name;
    String seeker_phone;
    String start;
    String end;
    String slat;
    String slon;
    String elat;
    String elon;
    String polyline;
    String date_time;

    public Companion(String id, String ride_id, String rider_id, String seeker_id, String seeker_name, String seeker_phone, String start, String end, String slat, String slon, String elat, String elon, String polyline, String date_time) {
        this.id = id;
        this.ride_id = ride_id;
        this.rider_id = rider_id;
        this.seeker_id = seeker_id;
        this.seeker_name = seeker_name;
        this.seeker_phone = seeker_phone;
        this.start = start;
        this.end = end;
        this.slat = slat;
        this.slon = slon;
        this.elat = elat;
        this.elon = elon;
        this.polyline = polyline;
        this.date_time = date_time;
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

    public String getSeeker_name() {
        return seeker_name;
    }

    public String getSeeker_phone() {
        return seeker_phone;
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

    public String getPolyline() {
        return polyline;
    }

    public String getDate_time() {
        return date_time;
    }
}
