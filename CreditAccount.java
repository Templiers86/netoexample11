public class CreditAccount extends Accaunt {
    public long creditLimit;

    public CreditAccount(long creditLimit) {
        super();
        this.creditLimit = creditLimit;
    }
    @Override
    public boolean pay(long amount) {
        long remaider = balance - amount;
        if (amount < 0) return false;
        if (remaider < -creditLimit) return false;
        balance -= amount; return true;
    }
}
