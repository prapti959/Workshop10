package Question5;


/**
 * Write a description of class NormalOrder here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
class NormalOrder extends Order {

    public NormalOrder(int orderId, String customerName, double amount) {
        super(orderId, customerName, amount);
    }

    @Override
    public double calculateFinalAmount() {
        double tax = super.calculateFinalAmount() * 0.05; // 5% tax
        return super.calculateFinalAmount() + tax;
    }

    public double calculateFinalAmount(double discountAmount) {
        return calculateFinalAmount() - discountAmount;
    }
}