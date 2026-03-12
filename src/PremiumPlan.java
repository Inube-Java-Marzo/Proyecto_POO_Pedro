// INHERITANCE: 'PremiumPlan' also inherits from 'Suscripcion'.
public class PremiumPlan extends Subscription {
    private int resolution; // Extra attribute only for Premium

    public PremiumPlan(String user, double price, int resolution) {
        super(user, price);
        this.resolution = resolution;
    }

    // POLYMORPHISM: Different behavior for the same method name.
    @Override
    public void getBenefits() {
        System.out.println("User: " + getUser() + " | PLAN: PREMIUM");
        System.out.println("- Quality: " + resolution + "K (Ultra HD)");
        System.out.println("- Ads: Disabled (Ad-free experience)");
        System.out.println("- Extras: Offline downloads enabled");
    }
}