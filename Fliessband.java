import java.util.ArrayList;

/**
 * Represents a conveyor belt (Fliessband) with a fixed number of positions.
 */
class Fliessband {

    /**
     * Number of positions on the conveyor belt.
     */
    static final int BANDGROESSE = 10;

    private ArrayList<Werkstueck> band;
    private boolean isFrei; // indicates whether the first position is free

    public Fliessband() {
        band = new ArrayList<Werkstueck>(BANDGROESSE);
        for (int i = 0; i < BANDGROESSE; i++) {
            band.add(null);
        }
        isFrei = true;
    }

    /**
     * Places the workpiece on the first position of the conveyor belt and returns true if successful.
     * If the first position is already occupied, the workpiece is not placed and false is returned.
     * (stueck must not be null)
     */
    public boolean put(Werkstueck stueck) {
        if (stueck == null) {
            System.out.println("Error in put: null workpiece");
            return false;
        }
        if (isFrei) {
            band.set(0, stueck);
            stueck.kommtAufsFliessband();
            isFrei = false;
            return true;
        } else {
            return false;
        }
    }

    /**
     * Removes the workpiece at position i (0 <= i < BANDGROESSE) from the conveyor belt and returns it.
     * If there is no workpiece at that position, returns null.
     */
    public Werkstueck remove(int i) {
        if (i < 0 || i >= BANDGROESSE) {
            System.out.println("Error in remove: invalid index");
            return null;
        }

        Werkstueck stueck = band.get(i);
        if (stueck != null) {
            stueck.verlaesstFliessband();
            band.set(i, null);
            if (i == 0) {
                isFrei = true;
            }
        }

        return stueck;
    }

    /**
     * Moves the conveyor belt one position forward and returns the workpiece that leaves the belt.
     * If no workpiece leaves the belt, returns null.
     */
    public Werkstueck turn() {
        // The last workpiece leaves the belt
        Werkstueck leaving = band.get(BANDGROESSE - 1);
        if (leaving != null) {
            leaving.verlaesstFliessband();
        }

        // Shift all workpieces one position forward (toward the end)
        for (int i = BANDGROESSE - 1; i > 0; i--) {
            band.set(i, band.get(i - 1));
        }

        // The first position becomes free
        band.set(0, null);
        isFrei = true;

        return leaving;
    }
}
