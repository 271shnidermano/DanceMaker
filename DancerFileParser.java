import java.io.IOException;
import java.nio.file.*;
import java.util.*;

/**
 * Reads dancers from a text file. One dancer per line, 4 fields separated by '|':
 *
 *   Name | availability slots (comma-separated) | dance preferences (comma-separated, best first) | max dances
 *
 * Example:
 *   Alice | Fri 19:00, Sat 14:00 | Jazz, Tap, Ballet | 2
 *
 * Blank lines and lines starting with '#' are ignored.
 */
public class DancerFileParser {

    public static List<Dancer> parse(String path) throws IOException {
        List<Dancer> dancers = new ArrayList<>();
        List<String> lines = Files.readAllLines(Paths.get(path));

        for (int i = 0; i < lines.size(); i++) {
            String line = lines.get(i).trim();
            if (line.isEmpty() || line.startsWith("#")) continue;

            String[] f = line.split("\\|", -1);
            if (f.length != 4) {
                throw new IllegalArgumentException("Line " + (i + 1) + ": expected 4 fields separated by '|', found " + f.length);
            }
            try {
                String name = f[0].trim();
                List<TimeSlot> avail = new ArrayList<>();
                for (String s : splitList(f[1])) avail.add(TimeSlot.parse(s));
                List<String> prefs = splitList(f[2]);
                int max = Integer.parseInt(f[3].trim());
                dancers.add(new Dancer(name, avail, prefs, max));
            } catch (RuntimeException e) {
                throw new IllegalArgumentException("Line " + (i + 1) + ": " + e.getMessage(), e);
            }
        }
        return dancers;
    }

    private static List<String> splitList(String field) {
        List<String> out = new ArrayList<>();
        for (String s : field.split(",")) {
            if (!s.trim().isEmpty()) out.add(s.trim());
        }
        return out;
    }
}