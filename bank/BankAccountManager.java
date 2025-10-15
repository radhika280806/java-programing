import java.util.*;
public class BankAccountManager{
	String AccountHolder;
	int AccountNumber;
     	float Balance;
	static final float min_balance = 100;
	BankAccountManager(String AccHold,int AccNo,float Bal)
	{
		AccountHolder=AccHold;
		AccountNumber=AccNo;
		Balance=Bal;
	
	}	 
	public void Deposit(float Amount){
		Balance +=Amount;
		System.out.println("Deposited $ " +Amount);
	}
 	public boolean withdrawl(float Amount){
	if(Balance>Amount && (Balance- Amount)>min_balance)
	{
	Balance -= Amount;
	System.out.println("withdrawn $ " + Amount);
	}
	else{
		System.out.println("Insufficient founds");
	}
}
                public void display(){
		System.out.println(" = = = Amount summary = = = ");
		System.out.println(" AccountHolder:_______  ");
		System.out.println(" Accountnumber:_______ ");
		System.out.println(" Balance:_______ ");
	}
	public static void main(String[] args){
		Scanner s=new Scanner(System.in);
		System.out.println("EnterAccount Holder Name:");
			     String AccHold = s.next();
		System.out.println("Enter Account Number:");
			     int AccNo = s.nextInt();
		System.out.println("Enter Initial Deposit $ ");
			     float Bal = s.nextFloat();
		BankAccountManager MyAccount = new BankAccountManager(AccHold,AccNo,Bal);
			     int choice = s.nextInt();
			     boolean running = true;
 		while(running){
			System.out.println(" = = = Banking operations = = = ");
			System.out.println("\n 1.Deposit \n 2.withdraw \n 3.display \n 4.exit");
			System.out.println("Enter your choice:");
			switch(choice){
				case 1:
				 	System.out.println("Enter Account :");
				  	 float Amount = s.nextFloat();
					MyAccount.Deposit(Amount);
					break;
				case 2:
					System.out.println("Enter Amount");
					float Amount1 = s.nextFloat();
					MyAccount.withdrawl(Amount1);
					break;
				case 3:
					MyAccount.display();
					break;
				case 4:
					running = false;
					System.out.println("Thankyou for using bank account manager:");
					break;
				default:
					System.out.println("Enter a valid choice");
					break;
  			}
		}
	}
}			           