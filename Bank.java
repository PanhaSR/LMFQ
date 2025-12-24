public class Bank {

    private static int balance = 0;

    // Deposit method (critical section)
    public synchronized void deposit() {
        balance += 100;
    }

    // Withdraw method (critical section)
    public synchronized void withdraw() {
        balance -= 100;
    }

    // Get balance
    public synchronized int getValue() {
        return balance;
    }

    // Method executed by threads
    public void runTask() {
        deposit();
        System.out.println("Value after deposit by "
                + Thread.currentThread().getName()
                + " : " + getValue());

        withdraw();
        System.out.println("Value after withdraw by "
                + Thread.currentThread().getName()
                + " : " + getValue());
    }
}
