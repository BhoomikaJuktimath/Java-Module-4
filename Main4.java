class Doctor {
    void consultationFee() {
        System.out.println("General doctor fee: Rs. 300");
    }
}

class Dentist extends Doctor {
    void consultationFee() {
        System.out.println("Dentist fee: Rs. 500");
    }
}

class Cardiologist extends Doctor {
    void consultationFee() {
        System.out.println("Cardiologist fee: Rs. 800");
    }
}

class Surgeon extends Doctor {
    void consultationFee() {
        System.out.println("Surgeon fee: Rs. 1000");
    }
}

public class Main4 {
    public static void main(String[] args) {
        Doctor d;

        d = new Dentist();
        d.consultationFee();

        d = new Cardiologist();
        d.consultationFee();

        d = new Surgeon();
        d.consultationFee();
    }
}
