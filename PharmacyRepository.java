package medicare;
import java.util.*;
public class PharmacyRepository {
 private final Map<String,Medicine> medicines=new LinkedHashMap<>();
 public void add(Medicine m){if(medicines.containsKey(m.getId()))throw new DuplicateRecordException("Medicine ID already exists.");medicines.put(m.getId(),m);}
 public Medicine find(String id){Medicine m=medicines.get(id);if(m==null)throw new RecordNotFoundException("Medicine not found: "+id);return m;}
 public List<Medicine> all(){return new ArrayList<>(medicines.values());}
}
