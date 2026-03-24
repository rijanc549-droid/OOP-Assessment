class BankAccount {
    double balance;

    // Constructor
    BankAccount(double b) {
        balance = b;
    }

    public double getBalance() {
        return balance;
    }
}

public class qn12 {

    private int customerId;
    private String name;
    private BankAccount account;

    // Constructor
    public qn12(int id, String n, BankAccount acc) {
        customerId = id;
        name = n;
        account = acc;
    }

    public int getCustomerId() { return customerId; }
    public String getName() { return name; }

    public static void main(String[] args) {

        
        BankAccount acc = new BankAccount(5000);

       
        qn12 c = new qn12(1, "Rijan", acc);

      
        System.out.println("Customer Name: " + c.getName());

       
        System.out.println("Balance: " + c.account.getBalance());
    }
}