final class CentralBankRules {
    void showRules() {
        System.out.println("Follow central bank regulations.");
    }
}

class Account {
    final String accountNumber;   

    Account(String acc) {
        this.accountNumber = acc;
    }

    final void bankPolicy() {     
        System.out.println("Standard bank policy.");
    }
}

class Savings extends Account {
    Savings(String acc) {
        super(acc);
    }
}

class Current extends Account {
    Current(String acc) {
        super(acc);
    }
}
