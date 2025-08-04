package com.allievo.rideshare.ModelClass;

public class NearByDrivers {

    String id;
    String name;
    String location;
    String distance;
    String status;
    String phone;

    public NearByDrivers(String id, String name, String location, String distance, String phone) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.distance = distance;
        this.phone = phone;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getLocation() {
        return location;
    }

    public String getDistance() {
        return distance;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getStatus() {
        return status;
    }

    public String getPhone() {
        return phone;
    }



}
