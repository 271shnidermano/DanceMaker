import java.util.ArrayList;
import java.util.List;

public class Dance {
    private final String name;
    private final TimeSlot timeSlot;
    private final int maxCast;                 // Integer.MAX_VALUE = no limit
    private final List<Dancer> cast = new ArrayList<>();

    public Dance(String name, TimeSlot timeSlot) {
        this(name, timeSlot, Integer.MAX_VALUE);
    }

    public Dance(String name, TimeSlot timeSlot, int maxCast) {
        this.name = name;
        this.timeSlot = timeSlot;
        this.maxCast = maxCast;
    }

    public String getName()        { return name; }
    public TimeSlot getTimeSlot()  { return timeSlot; }
    public int getMaxCast()        { return maxCast; }
    public List<Dancer> getCast()  { return cast; }
    public boolean isFull()        { return cast.size() >= maxCast; }

    @Override public String toString() { return name + " @ " + timeSlot; }
}