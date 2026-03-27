import java.util.ArrayList;

public class Order {
    private int orderNumber;
    private CafeCustomer customer;
    private ArrayList<MenuItem> items = new ArrayList<>();
    private boolean paid;
    private static int nextOrderNumber;

    public Order(CafeCustomer customer) {
        Order.nextOrderNumber++;
        this.customer = customer;
    }

    public void addItem(MenuItem item){
        if(this.items == null){
            throw new IllegalArgumentException("Item cannot be null");
        }
        this.items.add(item);
    }

    public double calculateTotal(){
        double sum = 0;
        for(MenuItem item : items){
            sum += item.getPrice();
        }
        return sum;
    }

    public int countItems(){
        int count = 0;
        for(MenuItem item : items){
            count++;
        }
        return count;
    }

    public void markAsPaid(){
        this.paid = true;
    }

    public static int getNextOrderNumber(){
        return nextOrderNumber;
    }

    @Override
    public String toString() {
        return "Order: "  +
                "orderNumber - " + orderNumber +
                ", customer - " + customer +
                ", items - " + items +
                ", paid - " + paid;
    }
}
