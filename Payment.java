package medicare;
public class Payment {
    private String id,billId,mode,date; private double amount;
    public Payment(String id,String billId,double amount,String mode,String date){this.id=id;this.billId=billId;this.amount=amount;this.mode=mode;this.date=date;}
    public String toString(){return id+" | Bill: "+billId+" | ₹"+amount+" | "+mode+" | "+date;}
}
