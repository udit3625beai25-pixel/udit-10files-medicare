package medicare;
import java.util.*;
public class BillingService {
 private final BillingRepository repo; private final PatientService patients; public BillingService(BillingRepository r,PatientService p){repo=r;patients=p;}
 public Bill create(String patientId,String description,double amount){patients.find(patientId);Bill b=new Bill(IdGenerator.next("B"),patientId,description,ValidationUtil.positive(amount,"Amount"));repo.save(b);return b;}
 public Payment pay(String billId,double amount,String mode,String date){for(Bill b:repo.bills())if(b.getId().equalsIgnoreCase(billId)){if(amount<b.calculateTotal())throw new InvalidInputException("Payment is less than bill total.");b.markPaid();Payment p=new Payment(IdGenerator.next("PAY"),billId,amount,mode,date);repo.addPayment(p);return p;}throw new RecordNotFoundException("Bill not found: "+billId);}
 public List<Bill> all(){return repo.bills();}
}
