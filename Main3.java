class Transport {
    void move() {
        System.out.println("Transport is moving");
    }
}

class Bus extends Transport {
    void carryPassengers() {
        System.out.println("Bus carries passengers");
    }
}

class Truck extends Transport {
    void carryGoods() {
        System.out.println("Truck carries goods");
    }
}

public class Main3 {
    public static void main(String[] args) {
        Bus b = new Bus();
        b.move();
        b.carryPassengers();

        Truck t = new Truck();
        t.move();
        t.carryGoods();
    }
}
