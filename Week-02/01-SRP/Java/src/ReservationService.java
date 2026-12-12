import java.util.ArrayList;
import java.util.List;

public class ReservationService {
    private final Course course;
    public final List<Reservation> rows = new ArrayList<>();
    public final List<Integer> charges = new ArrayList<>();
    public final List<String> messages = new ArrayList<>();

    public ReservationService(Course course) {
        this.course = course;
    }
    public String reserve(Student s) {
        if (!seats.available(course)) return "FULL";
        int total = pricing.price(s.plan(), course.fee);
        if (!payment.charge(total)) return "DECLINED";

        Reservation r = new Reservation(s.name(), course.title, total);
        seats.take(course);
        store.save(r);
        notifier.send(r);
        return "CONFIRMED";
    }
}
