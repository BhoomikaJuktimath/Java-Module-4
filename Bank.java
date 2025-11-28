interface Bank {
    double rateOfInterest();
}

class SBI implements Bank {
    public double rateOfInterest() {
        return 7.5;
    }
}

class HDFC implements Bank {
    public double rateOfInterest() {
        return 8.0;
    }
}

class TestBank {
    public static void main(String[] args) {
        Bank b1 = new SBI();
        Bank b2 = new HDFC();

        System.out.println(b1.rateOfInterest());
        System.out.println(b2.rateOfInterest());
    }
}
