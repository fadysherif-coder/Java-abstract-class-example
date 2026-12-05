abstract class Device {
    protected int ram;

    public void set(int ram) {
        this.ram = ram;
    }

    public int get() {
        return ram;
    }

    abstract void turnon();

    abstract void turnon(String time);
}

class Mobile extends Device {
    @Override
    void turnon() {
        System.out.println("Mobile turn on");
    }

    @Override
    void turnon(String time) {
        System.out.println("Mobile turn on in " + time);
    }
}

class Laptop extends Device {
    @Override
    void turnon() {
        System.out.println("Laptop turn on ");
    }

    @Override
    void turnon(String time) {
        System.out.println("Laptop turn on in " + time);
    }
}

public class Main {
    public static void main(String[] args) {
        Device m = new Mobile();
        m.turnon("12:00 PM");
        m.turnon();
        m.set(16);
        System.out.println("Mobile RAM: " + m.get());
        Device L = new Laptop();
        L.turnon("7:00 PM");
        L.turnon();
        L.set(32);
        System.out.println("Laptop RAM: " + L.get());
    }
}