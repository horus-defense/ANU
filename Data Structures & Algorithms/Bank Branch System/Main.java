void main() {
    BankSystem bank = new BankSystem();
    System.out.println(bank.openAccount("Ahmed"));
    System.out.println(bank.openAccount("Mohamed"));
    System.out.println(bank.openAccount("Ali"));

    bank.viewAccounts();

    System.out.println(bank.joinTellerLine(5001, 1000, "Deposit"));
    System.out.println(bank.joinTellerLine(5002, 500, "Deposit"));
    System.out.println(bank.joinTellerLine(5001, 200, "Withdraw"));
    System.out.println(bank.joinTellerLine(5003, 300, "Deposit"));

    System.out.println(bank.serveNextCustomer());
    System.out.println(bank.serveNextCustomer());
    System.out.println(bank.serveNextCustomer());
    System.out.println(bank.serveNextCustomer());

    System.out.println(bank.undoLastTransaction());
    System.out.println(bank.checkBalance(5001));
    bank.findTransactionByNumber(1003);

    System.out.println(bank.dashboard());

    System.out.println(bank.closeAccount(9999));
    System.out.println(bank.closeAccount(5001));
    System.out.println(bank.closeAccount(5003));
    System.out.println(bank.closeAccount(5003));

    System.out.println(bank.openAccount("Omar"));
    System.out.println(bank.joinTellerLine(5004, 100, "Deposit"));
    System.out.println(bank.closeAccount(5004));

    System.out.println(bank.serveNextCustomer());

    System.out.println(bank.joinTellerLine(5004, 100, "Withdraw"));
    System.out.println(bank.serveNextCustomer());

    System.out.println(bank.closeAccount(5004));

    System.out.println(bank.joinTellerLine(5004, 500, "Withdraw"));
    System.out.println(bank.serveNextCustomer());
    System.out.println(bank.checkBalance(5004));
    System.out.println(bank.dashboard());

    bank.findTransactionByAccount(5001);
    bank.findTransactionByAccount(9999);


    System.out.println(bank.openAccount(""));
    System.out.println(bank.openAccount("   "));
    System.out.println(bank.openAccount(null));

    System.out.println(bank.joinTellerLine(9999, 100, "Deposit"));
    System.out.println(bank.joinTellerLine(5001, 0, "Deposit"));
    System.out.println(bank.joinTellerLine(5001, -100, "Deposit"));
    System.out.println(bank.joinTellerLine(5001, 100, "Transfer"));

    System.out.println(bank.checkBalance(9999));

    bank.findTransactionByNumber(9999);

    for (int i = 0; i < 16; i++) {
        bank.joinTellerLine(5001, 10, "Deposit");
        bank.serveNextCustomer();
    }

    System.out.println(bank.joinTellerLine(5001, 10, "Deposit"));
    System.out.println(bank.serveNextCustomer());
    System.out.println(bank.dashboard());

    for (int i = 0; i < 79; i++) {
        bank.undoLastTransaction();
        bank.serveNextCustomer();
        bank.joinTellerLine(5001, 10, "Deposit");
    }

    bank.undoLastTransaction();

    System.out.println(bank.serveNextCustomer());
    System.out.println(bank.dashboard());
}
