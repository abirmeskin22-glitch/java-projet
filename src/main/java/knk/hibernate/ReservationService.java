package knk.hibernate;


import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.LongConsumer;

public class ReservationService {
    private static List<Reservationss> reservations = new ArrayList<>();

    public static void ajouter(Reservationss r) {
        reservations.add(r);
    }

    public static void annuler(int index) {
        if (index >= 0 && index < reservations.size()) {
            reservations.remove(index);
        }
    }

    public static List<Reservationss> getReservations() {
        return Collections.unmodifiableList(reservations);
    }

}