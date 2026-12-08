import java.util.ArrayList;
import java.util.List;

public class Dancer {
    private final String name;
    private final List<TimeSlot> availability;
    private final List<String> preferences;   // dance names, most wanted first
    private final int maxDances;
    private final List<Dance> assigned = new ArrayList<>();

    public Dancer(String name, List<TimeSlot> availability, List<String> preferences, int maxDances) {
        this.name = name;
        this.availability = availability;
        this.preferences = preferences;
        this.maxDances = maxDances;
    }

    public String getName()                { return name; }
    public List<TimeSlot> getAvailability() { return availability; }
    public List<String> getPreferences()   { return preferences; }
    public int getMaxDances()              { return maxDances; }
    public List<Dance> getAssigned()       { return assigned; }

    public boolean isAvailableAt(TimeSlot slot) { return availability.contains(slot); }
    public boolean isAtMax()                    { return assigned.size() >= maxDances; }

    /** True if the dancer is already in a dance at this exact time. */
    public boolean hasConflictAt(TimeSlot slot) {
        for (Dance d : assigned) if (d.getTimeSlot().equals(slot)) return true;
        return false;
    }

    @Override public String toString() { return name; }
}