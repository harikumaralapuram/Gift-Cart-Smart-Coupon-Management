import java.util.ArrayList;
import java.util.List;

public class ShoppingCart {
    private final List<CartItem> items = new ArrayList<>();
    private Coupon appliedCoupon;
    public void addProduct(Product product, int quantity){
        for(CartItem item:items){
            if(item.getProduct().getId().equalsIgnoreCase(product.getId())){
                item.setQuantity(item.getQuantity()+quantity); appliedCoupon=null; return;
            }
        }
        items.add(new CartItem(product, quantity)); appliedCoupon=null;
    }
    public boolean isEmpty(){ return items.isEmpty(); }
    public List<CartItem> getItems(){ return new ArrayList<>(items); }
    public double getSubtotal(){ double sum=0; for(CartItem i:items) sum+=i.getTotal(); return sum; }
    public void applyCoupon(Coupon coupon){ appliedCoupon=coupon; }
    public Coupon getAppliedCoupon(){ return appliedCoupon; }
    public double getDiscount(){ return appliedCoupon==null?0:appliedCoupon.calculateDiscount(getSubtotal()); }
    public double getFinalTotal(){ return Math.max(0,getSubtotal()-getDiscount()); }
    public void clear(){ items.clear(); appliedCoupon=null; }
}
