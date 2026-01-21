package atm;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class AtmOperationImpl implements AtmInterface {

	Atm atm=new Atm();
	Map<Double,String> ministmt=new HashMap<>();
	public void viewbalance() {
		System.out.println("AvailableBalance:"+atm.getBalance());
		 
		
	}

	
	public void withdrawAmount(double withdrawAmount) {
		if(withdrawAmount%100==0)
		{
			if(withdrawAmount<=atm.getBalance()) {
				System.out.println("collect the cash"+withdrawAmount);
				atm.setBalance(atm.getBalance()-withdrawAmount);
				ministmt.put(withdrawAmount,"amount withdraw");
				viewbalance();
				
			}
			else {
				System.out.println("Insufficient balance");
			}
			
		}
		else {
			System.out.println("enter the amount in terms of 100");
		}
		
	}

	
	public void depositAmount(double depositAmount) {
		 
		System.out.print("depositeamount is:"+depositAmount);
		atm.setBalance(atm.getBalance()+depositAmount);
		ministmt.put(depositAmount, "Deposited successfully");
		viewbalance();
	}

	
	public void viewMiniStatement() {
		Set<Double>set=ministmt.keySet();
		 for(Double d:set) {
			 System.out.print(d+"-"+ministmt.get(d));
		 }
		 
		
	}

}
