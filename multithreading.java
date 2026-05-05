public class multithreading {
    class BankAccount{
         private String accountNumber;
        private double balance;

        public BankAccount(String accNo, double balance) {
        this.accountNumber = accNo;
        this.balance = balance;
        }
           // synchronized = only one thread enters at a time
        public synchronized void deposit(double amt){ 
            balance += amt;
            System.out.println(Thread.currentThread().getName() +
                " deposited " + amount + " | Balance: " + balance);
        }
        public synchronized void withdraw(double amt){
            if (balance >= amount) {
            balance -= amount;
            System.out.println(Thread.currentThread().getName() +
                    " withdrew " + amount + " | Balance: " + balance);
        } else {
            System.out.println(Thread.currentThread().getName() +
                    " tried to withdraw " + amount + " | Insufficient balance: " + balance);
        }
        }
         public synchronized double getBalance() {
        return balance;
    }
    }
    class TransactionThread extends Thread{
        private BankAccount account;
        private String type; // "deposit" or "withdraw"

        public TransactionThread(BankAccount acc, String type) {
        this.account = acc;
        this.type = type;
    }

    @Override
    public void run(){
        for(int i=0 ; i < 4 ; i++){
            if(type.equalsIgnoreCase("deposit")){
                account.deposit(100);
            }else{
                account.withdraw(50); 
            }

             try {
                Thread.sleep(200); // small delay to simulate real-world timing
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
    }
     public static void main(String[] args) {

        BankAccount acc = new BankAccount("ACC123", 500);

        // Multiple users (threads)
        TransactionThread t1 = new TransactionThread(acc, "deposit");
        TransactionThread t2 = new TransactionThread(acc, "withdraw");
        TransactionThread t3 = new TransactionThread(acc, "withdraw");
        TransactionThread t4 = new TransactionThread(acc, "deposit");

        t1.setName("User-1");
        t2.setName("User-2");
        t3.setName("User-3");
        t4.setName("User-4");

        t1.start();
        t2.start();
        t3.start();
        t4.start();
    }
}
