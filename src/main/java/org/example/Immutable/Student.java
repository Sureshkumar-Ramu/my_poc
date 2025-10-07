package org.example.Immutable;

import java.util.Date;

public final class Student {
    private final String name;
    private final int age;
    private final Date DOB;
    private final Address address;

    public Student(String name,int age,Date dob,Address address){
        this.name=name;
        this.age=age;
        this.DOB=dob;
        this.address= new Address(address.getDoorNumber(),address.getStreetName(),address.getCity(),address.getPincode());
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public Date getDOB() {
        return DOB;
    }

    public Address getAddress() {
        return new Address(address.getDoorNumber(),address.getStreetName(),address.getCity(),address.getPincode());
    }
}
