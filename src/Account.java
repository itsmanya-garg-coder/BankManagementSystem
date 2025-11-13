public class Account {

    private int balance;
    private Integer accountNo;
    String name;

    Account(Integer accountNo, String name) {
        this.accountNo = accountNo;
        this.name = name;
        System.out.println("AccountNo: " + accountNo + " name: " + name);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Account)) return false;
        Account other = (Account) obj;
        return this.accountNo.equals(other.accountNo);
    }

    @Override
    public int hashCode() {
        return accountNo.hashCode();
    }

    @Override
    public String toString() {
        return "AccountNo: " + accountNo + ", Name: " + name + ", Balance: " + balance;
    }

    void addBalance() {

    }
    void subBalance() {

    }
}