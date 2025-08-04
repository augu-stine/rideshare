package com.allievo.rideshare.ModelClass;

public class MyVehicles {

    String id;
    String model_name;
    String make;
    String type;
    String gas;

    public MyVehicles(String id, String model_name, String make, String type, String gas) {
        this.id = id;
        this.model_name = model_name;
        this.make = make;
        this.type = type;
        this.gas = gas;
    }

    public String getId() {
        return id;
    }

    public String getModel_name() {
        return model_name;
    }

    public String getMake() {
        return make;
    }

    public String getType() {
        return type;
    }

    public String getGas() {
        return gas;
    }
}
