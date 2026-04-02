package Engine;

import java.util.ArrayList;
import java.util.Iterator;

public class EventsHandleing {
    public static ArrayList<Game_E> events = new ArrayList<>();

    public static void update(long current_t) {
        Iterator<Game_E> it = events.iterator();
        while (it.hasNext()) {
            Game_E e = it.next();
            if (current_t >= e.fire_at) {
                e.execute();
                it.remove();
            }
        }
    }
}