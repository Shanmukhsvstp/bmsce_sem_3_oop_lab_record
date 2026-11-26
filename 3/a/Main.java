abstract class EnergySource {
    int id;
    String name;
    double energy;

    EnergySource(int i, String n, double e) {
        id = i; name = n; energy = e;
    }

    abstract double calculateEfficiency();

    void display() {
        System.out.println(id+" "+name+" "+energy);
        System.out.println("Efficiency: "+calculateEfficiency()+"%");
    }
}

class SolarEnergy extends EnergySource {
    SolarEnergy(int i, String n, double e) {
        super(i,n,e);
    }
    double calculateEfficiency() {
        return (energy / 5000) * 100;
    }
}

class WindEnergy extends EnergySource {
    WindEnergy(int i, String n, double e) {
        super(i,n,e);
    }
    double calculateEfficiency() {
        return (energy / 8000) * 100;
    }
}

public class Main {
    public static void main(String[] args) {
        EnergySource e;

        e = new SolarEnergy(1,"Solar",4000);
        e.display();

        e = new WindEnergy(2,"Wind",6000);
        e.display();
    }
}
