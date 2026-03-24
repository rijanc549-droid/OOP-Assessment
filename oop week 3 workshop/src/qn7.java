class qn7 {
    int accNo;
    double balance;

   qn7(int a, double b) {
        accNo = a;
        balance = b;
    }

    public static void main(String[] args) {
        // Create object using constructor
       qn7 acc1 = new qn7(12345, 5000);

        // Print values
        System.out.println("Account No: " + acc1.accNo);
        System.out.println("Balance: " + acc1.balance);
    }
}
