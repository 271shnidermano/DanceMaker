import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        String file = args.length > 0 ? args[0] : "dancers.txt";
        List<Dancer> dancers = DancerFileParser.parse(file);

        // ---- Define your show here: one Dance per entry ----
        // new Dance(name, new TimeSlot(day, time))            -> unlimited cast size
        // new Dance(name, new TimeSlot(day, time), maxCast)   -> capped cast size
        Dance[] show = {
            new Dance("New Member Meeting",    new TimeSlot("Mon", "3:30"), 0),
            new Dance("Jazz",    new TimeSlot("Mon", "4:15"), 4),
            new Dance("Jazz",    new TimeSlot("Mon", "5:00"), 4),
            new Dance("Jazz",    new TimeSlot("Mon", "5:45"), 4),
            new Dance("Jazz",    new TimeSlot("Tue", "3:30"), 4),
            new Dance("Jazz",    new TimeSlot("Tue", "4:15"), 4),
            new Dance("Boosh",    new TimeSlot("Tue", "5:00"), 0),
            new Dance("Boosh",    new TimeSlot("Tue", "5:45"), 0),
            new Dance("Guest Piece",    new TimeSlot("Wed", "3:30"), 0),
            new Dance("Jazz",    new TimeSlot("Wed", "4:15"), 4),
            new Dance("Jazz",    new TimeSlot("Wed", "5:00"), 4),
            new Dance("Jazz",    new TimeSlot("Wed", "5:45"), 4),
            new Dance("Jazz",    new TimeSlot("Thu", "3:30"), 4),
            new Dance("Jazz",    new TimeSlot("Thu", "4:15"), 4),
            new Dance("Senior Piece",    new TimeSlot("Thu", "5:00"), 0),
            new Dance("Senior Piece",    new TimeSlot("Thu", "5:45"), 0),
        };
        

        Caster caster = new Caster();
        caster.cast(show, dancers);

        System.out.println("===== SHOW CAST LIST =====");
        for (Dance d : show) {
            String cap = d.getMaxCast() == Integer.MAX_VALUE ? "" : "/" + d.getMaxCast();
            System.out.printf("%-10s %-10s (%d%s): %s%n",
                    d.getName(), d.getTimeSlot(), d.getCast().size(), cap, d.getCast());
        }
        System.out.println();

        System.out.println("===== BY DANCER =====");
        for (Dancer p : dancers) {
            System.out.printf("%-8s (%d/%d): %s%n", p.getName(), p.getAssigned().size(), p.getMaxDances(), p.getAssigned());
        }

        if (!caster.getWarnings().isEmpty()) {
            System.out.println("\n===== WARNINGS =====");
            caster.getWarnings().forEach(w -> System.out.println("- " + w));
        }
    }
}