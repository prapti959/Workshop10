package Question5;


/**
 * Write a description of class Order here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */

class Order {
    private int orderId;
    private String customerName;
    private double amount;

    public Order(int orderId, String customerName, double amount) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.amount = amount;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }
    
    public int getOrderId() {
        return orderId;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }
    
    public String getCustomerName() {
        return customerName;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }    

    public double getAmount() {
        return amount;
    }

    public double calculateFinalAmount() {
        return amount;
    }

    @Override
    public String toString() {
        return "Order ID: " + orderId +
               "\nCustomer Name: " + customerName +
               "\nBase Amount: " + amount;
    }
}
