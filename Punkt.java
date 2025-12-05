public class Punkt {
    // Attribute für die Koordinaten des Punktes
    private double x; // x-Koordinate
    private double y; // y-Koordinate

    // Konstruktor zur Initialisierung eines Punktes
    public Punkt(double x, double y) {
        this.x = x;
        this.y = y;
    }

    // Getter für die x-Koordinate
    public double getX() {
        return x;
    }

    // Getter für die y-Koordinate
    public double getY() {
        return y;
    }

    // Methode zur Berechnung des euklidischen Abstands zu einem anderen Punkt
    public double getAbstand(Punkt p) {
        // Euklidische Abstand-Formel: sqrt((x2 - x1)^2 + (y2 - y1)^2)
        double dx = p.x - this.x;
        double dy = p.y - this.y;
        return Math.sqrt(dx * dx + dy * dy);
    }
}