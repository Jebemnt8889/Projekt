public class Kawa extends Napoj {
    private boolean zMlekiem;
    private Rozmiar rozmiar; // Użycie Enuma

    public Kawa(String nazwa, double cena, boolean zMlekiem, Rozmiar rozmiar) {
        super(nazwa, cena, true);
        this.zMlekiem = zMlekiem;
        this.rozmiar = rozmiar;
    }

    @Override
    public String pobierzOpis() {
        return "Pyszna kawusia: " + nazwa + ", Rozmiar: " + rozmiar;
    }

    // Wymóg: Nadpisany toString
    @Override
    public String toString() {
        return super.getNazwa() + " (" + rozmiar + ") - " + super.getCena() + " PLN";
    }

    // Gettery potrzebne do downcastingu w Main
    public boolean iszMlekiem() { return zMlekiem; }
}