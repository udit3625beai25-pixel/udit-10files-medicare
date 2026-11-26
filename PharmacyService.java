package medicare;
import java.util.*;
public class PharmacyService {
 private final PharmacyRepository repo; public PharmacyService(PharmacyRepository r){repo=r;}
 public Medicine add(String name,double price,int qty){Medicine m=new Medicine(IdGenerator.next("M"),ValidationUtil.required(name,"Medicine name"),ValidationUtil.positive(price,"Price"),ValidationUtil.positive(qty,"Quantity"));repo.add(m);return m;}
 public List<Medicine> all(){return repo.all();} public Medicine sell(String id,int qty){Medicine m=repo.find(id);m.reduceStock(qty);return m;}
}
