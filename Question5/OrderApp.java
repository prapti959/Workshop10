package Question5;


/**
 * Write a description of class OrderApp here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class OrderApp {
    public static void main(String[] args) {

        NormalOrder normal = new NormalOrder(101, "Ram", 5000);
        PremiumOrder premium = new PremiumOrder(102, "Sita", 8000);
        System.out.println(normal);
        System.out.println( normal.calculateFinalAmount());
        System.out.println( normal.calculateFinalAmount(500));

        System.out.println(premium);
        System.out.println(premium.calculateFinalAmount());
        System.out.println(premium.calculateFinalAmount(1000));
    }
}
