import java.util.*;
public class OnlineBank extends Bank{
	
	private ArrayList<Account> accounts=new ArrayList<>();
	
	void changeBalance() {
		
	}
	void addAccount(String name,Integer accountNo) {
		Account acc = new Account(accountNo, name);
		accounts.add(acc);
		Globals.nextAvailableAccount++;
		//System.out.println("bank");
	}
	void delAccount(Integer accountNo,String name) {
        Account acc= new Account(accountNo,name);
		accounts.remove(acc);
        System.out.println("Account "+accountNo+" has been deleted");
	}
    void showAllAccounts() {
        System.out.println("\n--- Accounts in this Bank ---");
        for (Account acc : accounts) {
            System.out.println(acc);
        }
    }
}
