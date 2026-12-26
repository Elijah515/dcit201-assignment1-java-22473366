// Name: Asamoah Elijah Adofo
// Student ID: 22473366
// Question: 1

public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet wallet1 = new MoMoWallet("John Stack", "0241234567", "1234");
        System.out.println(wallet1);
        MoMoWallet wallet2 = new MoMoWallet("Kofi Mensah", "0247654321", "5678");
        System.out.println(wallet2);

        //Deposit tests
        System.out.println("Valid deposit: " + wallet1.deposit(3000));
        System.out.println("Invalid deposit: " + wallet1.deposit(0));

        //Withdraw tests
        System.out.println("Valid withdrawal: " + wallet1.withdraw(1000, "1234"));
        System.out.println("Invalid withdrawal (wrong PIN): " + wallet1.withdraw(500,"0000"));
        System.out.println("Insufficient balance: " + wallet1.withdraw(5000, "1234"));
    
        System.out.println("Additional deposit: " + wallet1.deposit(3000));
        System.out.println("John's balance: " + wallet1.getBalance()); 
        System.out.println("Daily limit exceeded: " + wallet1.withdraw(4500, "1234"));
    
        //Transfer tests
        System.out.println("Successful transfer: " + wallet1.transfer(wallet2, 500, "1234"));
        System.out.println("John's balance after transfer: " + wallet1.getBalance());
        System.out.println("Kofi's balance after receiving transfer: " + wallet2.getBalance());
        System.out.println("Same wallet transfer: " + wallet1.transfer(wallet1, 100, "1234"));

        //Change PIN tests
        System.out.println("Successful PIN change: " + wallet1.changePin("1234", "4321"));
        System.out.println("Incorrect old PIN: " + wallet1.changePin("0000", "1111"));

        // Invalid phone number test
        try {
        MoMoWallet invalidWallet = new MoMoWallet("Test User", "12345", "1234");
                } catch (IllegalArgumentException e) {
        System.out.println("Invalid phone number rejected: " + e.getMessage());
        }
            
        System.out.println("\nFinal wallet balances:");
        System.out.println(wallet1);
        System.out.println(wallet2);
        }
}   


