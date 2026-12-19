import java.util.ArrayList;
import java.util.List;

class Sms {
    final List<String> messages = new ArrayList<>();

    public void send(Reservation r) {
        messages.add(r.student + ", " + r.course
            + " u konfirmua për " + euros(r.cents));
    }

    private String euros(int cents) {
        return String.format(java.util.Locale.ROOT, "%d,%02d €",
            cents / 100, cents % 100);
    }
}