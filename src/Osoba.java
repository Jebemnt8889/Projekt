public abstract class Osoba {
    protected String imie;
    protected String nazwisko;

    public Osoba(String imie, String nazwisko) {
        this.imie = imie;
        this.nazwisko = nazwisko;
    }

    // Metoda abstrakcyjna - każdy musi się jakoś przedstawić
    public abstract void przedstawSie();

    @Override
    public String toString() {
        return imie + " " + nazwisko;
    }
}