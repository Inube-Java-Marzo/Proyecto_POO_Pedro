// ABSTRACTION: This class is 'abstract' because is generic "Subscription"
// doesn't exist. It's just a concept or template for specific plans
public abstract class Subscription {

    // ENCAPSULATION: Attributes are 'private' to protect the data.
    // they cannot be modified directly from outside this class.
    private  String user;
    private double basePrice;

    //Constructor: Initializes the common data for any type of subscription
    public Subscription(String user, double basePrice) {
        this.user = user;
        this.basePrice = basePrice;
    }

    // POLYMORPHISM (Contract) An abstract method has no body.
    // It forces all child classes to define their own "getBenefits" logic
    public abstract void getBenefits();

    // ENCAPSULATION (Getters): public methods to safely read private data.
    public String getUser() {
        return user;
    }

    public double getBasePrice() {
        return basePrice;
    }



}
