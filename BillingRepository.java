package medicare;
import java.util.*;
public class BillingRepository {
 private final List<Bill> bills=new ArrayList<>(); private final List<Payment> payments=new ArrayList<>();
 public void save(Bill b){bills.add(b);} public void addPayment(Payment p){payments.add(p);} public List<Bill> bills(){return new ArrayList<>(bills);} public List<Payment> payments(){return new ArrayList<>(payments);}
}
