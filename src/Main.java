import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {
    private static final Scanner in = new Scanner(System.in);
    private static final Map<String,Product> products = new LinkedHashMap<>();
    private static final Map<String,Coupon> coupons = new LinkedHashMap<>();
    private static final ShoppingCart cart = new ShoppingCart();

    public static void main(String[] args){
        products.put("P101",new Product("P101","Gift Hamper",799));
        products.put("P102",new Product("P102","Coffee Mug",299));
        products.put("P103",new Product("P103","Teddy Bear",599));
        products.put("P104",new Product("P104","Scented Candle",399));
        products.put("P105",new Product("P105","Greeting Card",99));
        coupons.put("GIFT10",new Coupon("GIFT10",10,500));
        coupons.put("SAVE20",new Coupon("SAVE20",20,1000));
        coupons.put("WELCOME5",new Coupon("WELCOME5",5,0));

        System.out.println("==============================================");
        System.out.println("       GIFT CART - SMART COUPON MANAGEMENT");
        System.out.println("==============================================");
        boolean running=true;
        while(running){
            menu();
            int choice=readInt("Enter your choice: ");
            switch(choice){
                case 1 -> showProducts();
                case 2 -> addToCart();
                case 3 -> viewCart();
                case 4 -> showCoupons();
                case 5 -> applyCoupon();
                case 6 -> checkout();
                case 7 -> { running=false; System.out.println("Thank you for shopping with Gift Cart!"); }
                default -> System.out.println("Invalid choice. Select 1 to 7.");
            }
            System.out.println();
        }
    }
    private static void menu(){
        System.out.println("--------------- MAIN MENU ----------------");
        System.out.println("1. View Products\n2. Add Product to Cart\n3. View Shopping Cart");
        System.out.println("4. View Available Coupons\n5. Apply Coupon\n6. Checkout\n7. Exit");
        System.out.println("------------------------------------------");
    }
    private static void showProducts(){
        System.out.printf("%-8s %-24s %s%n","ID","Product","Price");
        for(Product p:products.values()) System.out.println(p);
    }
    private static void addToCart(){
        showProducts();
        System.out.print("Enter product ID: ");
        Product p=products.get(in.nextLine().trim().toUpperCase());
        if(p==null){ System.out.println("Product not found."); return; }
        int qty=readInt("Enter quantity: ");
        if(qty<=0){ System.out.println("Quantity must be greater than zero."); return; }
        cart.addProduct(p,qty);
        System.out.println("Product added to cart successfully.");
    }
    private static void viewCart(){
        if(cart.isEmpty()){ System.out.println("Your cart is empty."); return; }
        System.out.println("\nYour Shopping Cart");
        for(CartItem item:cart.getItems()) System.out.println(item);
        System.out.printf("Subtotal: Rs. %.2f%n",cart.getSubtotal());
        if(cart.getAppliedCoupon()!=null){
            System.out.println("Coupon: "+cart.getAppliedCoupon().getCode());
            System.out.printf("Discount: Rs. %.2f%n",cart.getDiscount());
        }
        System.out.printf("Total: Rs. %.2f%n",cart.getFinalTotal());
    }
    private static void showCoupons(){
        System.out.println("GIFT10   - 10% off on orders of Rs. 500 or more");
        System.out.println("SAVE20   - 20% off on orders of Rs. 1000 or more");
        System.out.println("WELCOME5 - 5% off on any order");
    }
    private static void applyCoupon(){
        if(cart.isEmpty()){ System.out.println("Add products before applying a coupon."); return; }
        showCoupons();
        System.out.print("Enter coupon code: ");
        Coupon c=coupons.get(in.nextLine().trim().toUpperCase());
        if(c==null) System.out.println("Invalid coupon code.");
        else if(!c.isEligible(cart.getSubtotal()))
            System.out.printf("Minimum cart value for this coupon is Rs. %.2f.%n",c.getMinimumCartValue());
        else { cart.applyCoupon(c); System.out.printf("Coupon applied! You saved Rs. %.2f.%n",cart.getDiscount()); }
    }
    private static void checkout(){
        if(cart.isEmpty()){ System.out.println("Your cart is empty."); return; }
        viewCart();
        System.out.println("Order placed successfully!");
        System.out.printf("Amount paid: Rs. %.2f%n",cart.getFinalTotal());
        cart.clear();
    }
    private static int readInt(String prompt){
        while(true){
            System.out.print(prompt);
            try { return Integer.parseInt(in.nextLine().trim()); }
            catch(NumberFormatException e){ System.out.println("Please enter a valid whole number."); }
        }
    }
}
