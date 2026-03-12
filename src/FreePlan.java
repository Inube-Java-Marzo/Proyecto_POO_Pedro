// INHERITANCE: 'FreePlan' is a child of 'Suscripcion'. 
// It reuses the user and price logic from the parent.
public class FreePlan extends Subscription {

    public FreePlan(String user) {
        // 'super' calls the parent constructor. Price is always 0.0 for Free.
        super(user, 0.0);
    }

    // POLYMORPHISM: We provide a specific implementation for this plan.
    @Override
    public void getBenefits() {
        System.out.println("User: " + getUser() + " | PLAN: FREE");
        System.out.println("- Quality: 480p (Standard Definition)");
        System.out.println("- Ads: Enabled every 10 minutes");
    }
}