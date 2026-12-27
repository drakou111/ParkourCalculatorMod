package de.legoshi.parkourcalc.core.sim;

import java.util.Collections;
import java.util.Map;
import java.util.TreeMap;

public final class LookedBoxes {

    public static final LookedBoxes NONE = new LookedBoxes(Collections.<String, Hitbox>emptyMap());

    private final Map<String, Hitbox> boxes;

    private LookedBoxes(Map<String, Hitbox> boxes) {
        this.boxes = boxes;
    }

    public static LookedBoxes of(Map<String, double[]> values) {
        LookedBoxes out = NONE;
        if (values == null) return out;
        for (Map.Entry<String, double[]> e : values.entrySet()) {
            Hitbox box = Hitbox.of(e.getValue());
            if (box != null) out = out.with(e.getKey(), box);
        }
        return out;
    }

    public Map<String, double[]> values() {
        Map<String, double[]> out = new TreeMap<>();
        for (Map.Entry<String, Hitbox> e : boxes.entrySet()) out.put(e.getKey(), e.getValue().values());
        return out;
    }

    public boolean isEmpty() {
        return boxes.isEmpty();
    }

    public Hitbox get(String block) {
        return boxes.get(block);
    }

    public LookedBoxes with(String block, Hitbox box) {
        if (box.equals(boxes.get(block))) return this;
        Map<String, Hitbox> next = new TreeMap<>(boxes);
        next.put(block, box);
        return new LookedBoxes(next);
    }

    @Override
    public boolean equals(Object other) {
        return other instanceof LookedBoxes && boxes.equals(((LookedBoxes) other).boxes);
    }

    @Override
    public int hashCode() {
        return boxes.hashCode();
    }
}
