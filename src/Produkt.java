import java.util.Objects;

public abstract class Produkt implements Comparable<Produkt> {
    protected String nazwa;
    protected double cena;

    public Produkt(String nazwa, double cena) {
        this.nazwa = nazwa;
        this.cena = cena;
    }

    public double getCena() { return cena; }
    public String getNazwa() { return nazwa; }

    // Wymóg: Metoda abstrakcyjna (każdy produkt musi mieć opis)
    public abstract String pobierzOpis();

    // Wymóg: Comparable (domyślne sortowanie po nazwie)
    @Override
    public int compareTo(Produkt inny) {
        return this.nazwa.compareTo(inny.nazwa);
    }

    // Wymóg: Equals i HashCode (bardzo ważne na obronie!)
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Produkt produkt = (Produkt) o;
        return Double.compare(produkt.cena, cena) == 0 &&
                nazwa.equals(produkt.nazwa);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nazwa, cena); // Wymaga import java.util.Objects;
    }
}