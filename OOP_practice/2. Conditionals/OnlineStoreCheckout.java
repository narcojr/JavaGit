
public class OnlineStoreCheckout {
    public static void main(String[] args) {
        double totalAmount = 90.0; 
        boolean hasDiscountCoupon = false; 

        if (totalAmount >= 100.0 || hasDiscountCoupon) {
            System.out.println("Checkout approved! You qualify for the promotion.");
        } else {
            System.out.println("Checkout not approved. Minimum purchase or discount coupon required.");
        }
    }
}