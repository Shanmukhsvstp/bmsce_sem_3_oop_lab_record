
interface ParkingCharge {
    double calculateCharge();
    void displayParkingDetails();
}

class VehicleParking {
    String number, type;
    int hours;

    VehicleParking(String n, String t, int h) {
        number=n; type=t; hours=h;
    }
}

class TwoWheeler extends VehicleParking implements ParkingCharge {
    TwoWheeler(String n, int h) {
        super(n,"Two Wheeler",h);
    }

    public double calculateCharge() {
        return Math.min(hours,2)*20 + Math.max(0,hours-2)*10;
    }

    public void displayParkingDetails() {
        System.out.println(number+" "+type+" "+hours);
        System.out.println("Charge: Rs."+calculateCharge());
    }
}

class FourWheeler extends VehicleParking implements ParkingCharge {
    FourWheeler(String n, int h) {
        super(n,"Four Wheeler",h);
    }

    public double calculateCharge() {
        return Math.min(hours,2)*50 + Math.max(0,hours-2)*30;
    }

    public void displayParkingDetails() {
        System.out.println(number+" "+type+" "+hours);
        System.out.println("Charge: Rs."+calculateCharge());
    }
}

public class Main {
    public static void main(String[] args) {
        ParkingCharge p;

        p = new TwoWheeler("KA01AB1234",4);
        p.displayParkingDetails();

        p = new FourWheeler("KA02CD5678",3);
        p.displayParkingDetails();
    }
}
