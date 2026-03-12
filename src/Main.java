import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        // POLYMORPHISM: We create a list of the PARENT type (Suscripcion).
        // This list can hold any object that "is-a" Suscripcion.
        List<Subscription> catalog = new ArrayList<>();

        // Adding different types of objects to the same list.
        catalog.add(new FreePlan("Pedro_FullStack"));
        catalog.add(new PremiumPlan("Areli_Manager", 15.99, 4));

        System.out.println("=== STREAMMASTER SYSTEM STATUS ===");

        // Process the objects in a uniform way.
        for (Subscription s : catalog) {
            // DYNAMIC BINDING: At runtime, Java knows which "getBenefits"
            // to execute based on the actual object type (Free or Premium).
            s.getBenefits();
                    System.out.println("Monthly Cost: $" + s.getBasePrice());
                    System.out.println("---------------------------------");


        }
    }
}
