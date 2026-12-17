package MiniProject;

import java.math.BigDecimal;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class BankAccount {
    String name;
    BigDecimal balance;
    private final Lock lock = new ReentrantLock();
    BankAccount(String name) {
        this.name = name;
        this.balance = new BigDecimal(0);
    }

    public void deposit(BigDecimal amount) {

        lock.lock();
        try{
            if(amount.compareTo(BigDecimal.ZERO) <= 0) {
                System.out.println("Invalid amount");
                return;
            }
            balance = balance.add(amount);
            System.out.println(Thread.currentThread().getName()+" deposited "+amount);
        }finally {
            lock.unlock();
        }
    }
    public void withdraw(BigDecimal amount) throws InSufficientFundException{
        lock.lock();
        try{
                if(amount.compareTo(BigDecimal.ZERO) <= 0) {
                    System.out.println("Invalid amount");
                    return;
                }
                if(amount.compareTo(balance)>0)
                {
                    throw new InSufficientFundException("You have not enough Balance");
                }
                balance = balance.subtract(amount);
                System.out.println(Thread.currentThread().getName()+" withdraw "+amount);
            }finally {
                lock.unlock();
            }

    }
    public BigDecimal getBalance() {
        lock.lock();
        try{
            return balance;
        }finally {
            lock.unlock();
        }
    }
}
