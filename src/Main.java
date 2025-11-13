
public class Main {
	public static void main(String args[]) {
        OnlineBank GARG=new OnlineBank();
		Customer ob1=new Customer("manya",GARG);
		ob1.addAccount();
        ob1.deleteAccount();
        System.out.println("AccountNo. of  is "+ob1.getAccountNo());
        Customer ob2=new Customer("gudika",GARG);
        ob2.addAccount();
       // ob1.deleteAccount();
        GARG.showAllAccounts();
		//System.out.println(Globals.nextAvailableAccount);
	}
}
