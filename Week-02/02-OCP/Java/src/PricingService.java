import java.util.HashMap;
import java.util.Map;

@FunctionalInterface
interface Policy {
    int price(int fee);
}

public class PricingService {
    private final Map<String, Policy> plans = new HashMap<>();

    public PricingService() {
        register("STANDARD", fee -> fee);
        register("STUDENT", fee -> (int) (fee * 90L / 100));
        register("PROFESSOR", fee -> (int) (fee * 80L / 100));
        register("ALUMNI", fee -> (int) (fee * 85L / 100));
        register("STAFF", fee -> (int) (fee * 75L / 100));
    }

    public void register(String plan, Policy rule) {
        plans.put(plan, rule);
    }

    public int price(String plan, int fee) {
        Policy rule = plans.getOrDefault(plan, currentFee -> currentFee);
        return rule.price(fee);
    }
}
