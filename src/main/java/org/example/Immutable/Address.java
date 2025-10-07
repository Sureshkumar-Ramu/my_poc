package org.example.Immutable;

public final class Address {

    private final String doorNumber;

    private  final String streetName;

    private final String city;

    private int pincode;

    public Address(String doorNumber,String streetName,String city,int pincode){
        this.doorNumber=doorNumber;
        this.streetName=streetName;
        this.city=city;
        this.pincode=pincode;
    }

    public String getDoorNumber() {
        return doorNumber;
    }

    public String getStreetName() {
        return streetName;
    }

    public String getCity() {
        return city;
    }

    public int getPincode() {
        return pincode;
    }
}
