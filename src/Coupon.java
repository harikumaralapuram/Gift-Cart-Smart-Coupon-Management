public class Coupon {
    private final String code;
    private final double discountPercent, minimumCartValue;
    public Coupon(String code, double discountPercent, double minimumCartValue){
        this.code=code; this.discountPercent=discountPercent; this.minimumCartValue=minimumCartValue;
    }
    public String getCode(){ return code; }
    public double getMinimumCartValue(){ return minimumCartValue; }
    public boolean isEligible(double total){ return total >= minimumCartValue; }
    public double calculateDiscount(double total){ return total*discountPercent/100.0; }
}
