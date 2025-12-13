import java.util.Comparator;

public class CenaComparator implements Comparator<Produkt> {
    @Override
    public int compare(Produkt p1, Produkt p2) {
        // Sortowanie od najtańszego
        return Double.compare(p1.getCena(), p2.getCena());
    }
}