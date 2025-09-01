public class SimpleAccaunt extends Accaunt {

    @Override
    public boolean pay(long amount) {
        if (amount < 0 || amount > balance) return false;
        balance -= amount; return true;
    }
}
