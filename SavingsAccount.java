
public class SavingsAccount {
    public double balance;
    public double interestRate;
    public String name;
        
        public double calcinterest(){
            double interest = balance * (interestRate / 100);
            return interest;
        }

        public void deposit(int x){
            balance += x;
        }

        public void displayCustomer(){
        System.out.println("Name: " + name);
        System.out.println("Balance: " + balance);
        System.out.println("Rate: " + interestRate + "%");
         }
         
}
