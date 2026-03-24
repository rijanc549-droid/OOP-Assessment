public class qn4 {
    public static void main(String[] args) {

        // Creating object
        qn3 acc1 = new qn3();

        // Initializing attributes
        acc1.accountNumber = 12345;
        acc1.balance = 5000.75;
        acc1.accountHolderName = "Rijan";
        acc1.accountHolderAddress = "Kathmandu";

        // Display values
        System.out.println("Account Number: " + acc1.accountNumber);
        System.out.println("Balance: " + acc1.balance);
        System.out.println("Name: " + acc1.accountHolderName);
        System.out.println("Address: " + acc1.accountHolderAddress);
    }
}

