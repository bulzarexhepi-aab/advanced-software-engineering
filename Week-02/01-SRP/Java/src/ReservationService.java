import java.util.ArrayList;
import java.util.List;

public class ReservationService {
    private final Course course;
    private final Pricing pricing = Pricing.configure();
    private final MemoryStore store = new MemoryStore();
    private final Sms notifier = new Sms();
    public final List<Reservation> rows = store.rows;
    public final List<Integer> charges = new ArrayList<>();
    public final List<String> messages = notifier.messages;

    public ReservationService(Course course) {
        this.course = course;
    }
    public String reserve(Student s) {
        if (course.seats <= 0) return "FULL";
        int total = pricing.price(s.plan, course.fee);
        charges.add(total);
        course.seats--;
        Reservation r = new Reservation(s.name, course.title, total);
        store.save(r);
        notifier.send(r);
        return "CONFIRMED";
    }
}
