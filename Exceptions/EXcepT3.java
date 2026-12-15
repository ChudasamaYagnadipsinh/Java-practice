
class NotSufficientFundException extends Exception {
    public NotSufficientFundException(String msg) {
        super(msg);
    }
}

class AmountWithdraw {
    double amount;

    AmountWithdraw(double amount) {
        this.amount = amount;
    }

    void withdraw(double value) throws NotSufficientFundException {
        if (value <= 0) {
            throw new IllegalArgumentException("Invalid withdrawal amount");
        }

        if (amount < value) {
            throw new NotSufficientFundException(
                    "You don't have sufficient funds"
            );
        } else {
            amount -= value;
            System.out.println("Withdrawal successful!");
        }
    }

    double getAmount() {
        return amount;
    }
}

class ExceptionT3 {
    public static void main(String[] args) {

        AmountWithdraw am = new AmountWithdraw(1000);

        try {
            am.withdraw(500);
            am.withdraw(700);
            System.out.println("Remaining balance: " + am.getAmount());


        } catch (NotSufficientFundException e) {
            System.out.println(e.getMessage());
        }
    }
}
