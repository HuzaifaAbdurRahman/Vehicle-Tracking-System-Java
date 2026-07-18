abstract class Vehicle { 
    public int registrationNumber;
    public String model;
    public abstract void displayDetails();
    public abstract void updateLocation();
}

interface Trackable {
    void setLocation();
    void getLocation();
}

class Car extends Vehicle implements Trackable {
    public String location;
    @Override
    public void displayDetails() {
        System.out.println("Car Model: " +model+", Registration Number: " + registrationNumber);
    }
    @Override
    public void updateLocation() {
        System.out.println("Updating car location");
    }
    @Override
    public void setLocation() {
        System.out.println("Setting car location");
    }
    @Override
    public void getLocation() {
        System.out.println("Getting car location");
    }
}

class Truck extends Vehicle implements Trackable {
    @Override
    public void displayDetails() {
        System.out.println("Truck Model: " + model +", Registration Number: " + registrationNumber);
    }
    @Override
    public void updateLocation() {
        System.out.println("Updating truck location");
    }
    @Override
    public void setLocation() {
        System.out.println("Setting truck location");
    }
    @Override
    public void getLocation() {
        System.out.println("Getting truck location");
    }
}
public class Main {
    public static void main(String[] args) {
        Vehicle V1=new Car();
        V1.model="Toyota";
        V1.registrationNumber=12345;
        Car C1=(Car) V1;
        C1.displayDetails();
        C1.setLocation();
        C1.getLocation();
        System.err.println("");
        Vehicle v2=new Truck();
        v2.model="Mercedes";
        v2.registrationNumber = 67890;
        Truck T1=(Truck) v2;
        T1.displayDetails();
        T1.setLocation();
        T1.getLocation();

    }
}



 































