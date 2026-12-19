import java.util.HashMap;
import java.util.Map;

@FunctionalInterface
interface Policy {
    int price(int fee);
}

class Pricing {
    private final Map<String, Policy> plans = new HashMap<>();

    static Pricing configure() {
        Pricing pricing = new Pricing();
        pricing.register("STUDENT", fee -> (int) (fee * 90L / 100));
        pricing.register("PROFESSOR", fee -> (int) (fee * 80L / 100));
        pricing.register("ALUMNI", fee -> (int) (fee * 85L / 100));
        return pricing;
    }

    void register(String plan, Policy rule) {
        plans.put(plan, rule);
    }

    int price(String plan, int fee) {
        Policy rule = plans.getOrDefault(plan, currentFee -> currentFee);
        return rule.price(fee);
    }
}
