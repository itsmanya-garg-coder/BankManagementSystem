
public class Customer {

    private OnlineBank bank;          // which bank this customer belongs to
    private Integer accountNo;  // their account number
    private String name;
	Customer(String name, OnlineBank bank){
        this.name=name;
        this.bank=bank;
	}
	void setAccount(Integer tempAccount) {
        this.accountNo =tempAccount;
	}
    Integer getAccountNo() {
        return accountNo;
    }
	void addAccount() {
		Integer tempAccount=Globals.nextAvailableAccount;
		bank.addAccount(name,tempAccount);
		setAccount(tempAccount);
		System.out.println("customer added successfully Account No.: "+accountNo+" name: "+name);
	}
	void deleteAccount() {
        bank.delAccount(accountNo,name);
        this.accountNo=null;
        System.out.println("customer deleted successfully name: "+name);
	}

	void deposit(int cash) {
		//Cashier.deposit();
	}
	void widraw() {
		
	}
	void transfer() {
		
	}
	int viewBalance() {
		return 0;
	}
	void UPI() {
		
	}
}
