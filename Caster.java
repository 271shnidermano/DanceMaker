import java.util.*;

/**
 * Casts dancers into the dances of a show.
 *
 * Strategy: go through preference ranks one at a time (everyone's 1st choice,
 * then everyone's 2nd choice, ...). Within a rank, dancers with the fewest dances
 * so far go first, which spreads casting fairly. A dancer is only cast if they are
 * available at the dance's time slot, are under their max, have no other dance at
 * that same time, and the dance is not full.
 */
public class Caster {
    private final List<String> warnings = new ArrayList<>();

    public List<String> getWarnings() { return warnings; }

    public void cast(Dance[] show, List<Dancer> dancers) {
        warnings.clear();

        // Index dances by lowercase name; reset any previous casting.
        Map<String, Dance> byName = new LinkedHashMap<>();
        for (Dance d : show) {
            if (d == null) continue;
            d.getCast().clear();
            if (byName.putIfAbsent(d.getName().toLowerCase(), d) != null) {
                warnings.add("Duplicate dance name '" + d.getName() + "' in show; only the first is used.");
            }
        }
        for (Dancer p : dancers) p.getAssigned().clear();

        // Warn about preferences that match no dance.
        for (Dancer p : dancers) {
            for (String pref : p.getPreferences()) {
                if (!byName.containsKey(pref.toLowerCase())) {
                    warnings.add(p.getName() + " listed unknown dance '" + pref + "'.");
                }
            }
        }

        int maxRank = 0;
        for (Dancer p : dancers) maxRank = Math.max(maxRank, p.getPreferences().size());

        for (int rank = 0; rank < maxRank; rank++) {
            final int r = rank;
            List<Dancer> order = new ArrayList<>();
            for (Dancer p : dancers) if (p.getPreferences().size() > r) order.add(p);
            // Fewest assignments first; stable sort keeps file order for ties.
            order.sort(Comparator.comparingInt(p -> p.getAssigned().size()));

            for (Dancer p : order) {
                Dance d = byName.get(p.getPreferences().get(r).toLowerCase());
                if (d != null && canCast(p, d)) {
                    d.getCast().add(p);
                    p.getAssigned().add(d);
                }
            }
        }

        for (Dancer p : dancers) {
            if (p.getAssigned().isEmpty()) warnings.add(p.getName() + " was not cast in any dance.");
        }
    }

    private boolean canCast(Dancer p, Dance d) {
        return !d.isFull()
            && !p.isAtMax()
            && p.isAvailableAt(d.getTimeSlot())
            && !p.hasConflictAt(d.getTimeSlot())
            && !d.getCast().contains(p);
    }
}