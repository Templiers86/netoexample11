public abstract class Accaunt {

    protected long balance;

    public Accaunt(){
        this.balance = 0;
    }

    public boolean add(long amount) {
        if (amount < 0) return false;
        balance += amount; return true;
    }

    public abstract boolean pay(long amount);

    public boolean transfer(Accaunt accaunt, long amount) {
        if(this.pay(amount)) return accaunt.add(amount);
        return false;
    }
    public long getBalance() {return balance;}
}
