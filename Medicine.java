package medicare;
public class Medicine {
    private String id,name; private double price; private int quantity;
    public Medicine(String id,String name,double price,int quantity){this.id=id;this.name=name;this.price=price;this.quantity=quantity;}
    public String getId(){return id;} public String getName(){return name;} public double getPrice(){return price;} public int getQuantity(){return quantity;}
    public void reduceStock(int amount){if(amount<=0||amount>quantity)throw new InvalidInputException("Insufficient or invalid stock quantity.");quantity-=amount;}
    public String toString(){return id+" | "+name+" | ₹"+price+" | Stock: "+quantity;}
}
