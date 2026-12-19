public class PricingInterface {
    static Pricing configure() {
        return Pricing.configure();
    }

    public static void main(String[] args) {
        Pricing p = configure();

        System.out.println(p.price("STUDENT", 10000));
        System.out.println(p.price("PROFESSOR", 10000));
        System.out.println(p.price("ALUMNI", 10000));
        System.out.println(p.price("STANDARD", 10000));
    }
}