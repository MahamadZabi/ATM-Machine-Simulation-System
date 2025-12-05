package ATM_Project;


import java.util.HashMap;
import java.util.Map;

public class atmoperation implements machine{
    ATM atm=new ATM();
    Map<Double,String> ministmt=new HashMap<>();
    
    public void viewBalance() {
        System.out.println("Available Balance is :"+atm.getBalance()+"\n");

    }

    
    public void withdrawAmount(double withdrawAmount) {
        if(withdrawAmount%500==0) {
            if (withdrawAmount <= atm.getBalance()) {
                ministmt.put(withdrawAmount, " Amount has been debited");
                System.out.println("\nCollect the Cash " + withdrawAmount);
                atm.setBalance(atm.getBalance() - withdrawAmount);
                viewBalance();
            } else {
                System.out.println("Insufficient Balance !!");
            }
        }
        else {
            System.out.println("Please enter the amount in multipal of 500");
        }

    }

    
    public void depositAmount(double depositAmount) {
        ministmt.put(depositAmount," Amount has been credited");
        System.out.println("\n"+depositAmount+" Deposited Successfully !!");
        atm.setBalance(atm.getBalance()+depositAmount);
        viewBalance();

    }

    @Override
    public void viewMiniStatement() {
        for(Map.Entry<Double,String> m:ministmt.entrySet()){
            System.out.println(m.getKey()+""+m.getValue());
        }

    }
}
