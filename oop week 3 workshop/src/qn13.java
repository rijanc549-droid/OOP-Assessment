class qn13 {
    int accNo;
    double balance;

    // Default constructor
    qn13() {
        accNo = 0;
        balance = 0;
    }

    // Constructor with account number
    qn13(int a) {
        accNo = a;
        balance = 0;
    }

    // Constructor with account number and balance
    qn13(int a, double b) {
        accNo = a;
        balance = b;
    }

    // Method to display values
    void display() {
        System.out.println("Account No: " + accNo + ", Balance: " + balance);
    }

    public static void main(String[] args) {

        qn13 b1 = new qn13();
        qn13 b2 = new qn13(123);
        qn13 b3 = new qn13(456, 5000);

        b1.display();
        b2.display();
        b3.display();
    }
}
