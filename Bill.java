package medicare;
public class Bill implements Payable {
    private String id,patientId,description; private double amount; private boolean paid;
    public Bill(String id,String patientId,String description,double amount){this.id=id;this.patientId=patientId;this.description=description;this.amount=amount;this.paid=false;}
    public String getId(){return id;} public String getPatientId(){return patientId;} public double calculateTotal(){return amount;} public void markPaid(){paid=true;}
    public String toString(){return id+" | Patient: "+patientId+" | "+description+" | Total: ₹"+calculateTotal()+" | "+(paid?"Paid":"Pending");}
}
