package MiniProject;

import java.math.BigDecimal;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class AccountHandler {
    public static  void main(String[] args){
        ExecutorService executorService = Executors.newFixedThreadPool(3);
        BankAccount account = new BankAccount("Yagnadip");

        executorService.submit(()->account.deposit(new BigDecimal(10000)));
        executorService.submit(()->{
            try {
                account.withdraw(new BigDecimal(10000));
            }catch (InSufficientFundException e){
                System.out.println(e.getMessage());
            }
        });
        executorService.submit(()->{
            try {
                account.withdraw(new BigDecimal(10000));
            }catch (InSufficientFundException e){
                System.out.println(e.getMessage());
            }
        });
        executorService.submit(()->{
            try {
                account.withdraw(new BigDecimal(10000));
            }catch (InSufficientFundException e){
                System.out.println(e.getMessage());
            }
        });

        Callable<BigDecimal> caller = ()->account.getBalance();
        Future<BigDecimal> futureBalance = executorService.submit(caller);

        try{
            System.out.println(futureBalance.get());
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
        executorService.shutdown();
    }
}
