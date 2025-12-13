public class Klient extends Osoba {
    private int punktyLojalnosciowe;

    public Klient(String imie, String nazwisko) {
        super(imie, nazwisko);
        this.punktyLojalnosciowe = 0;
    }

    @Override
    public void przedstawSie() {
        System.out.println("Dzień dobry, nazywam się " + imie + " " + nazwisko + ".");
    }

    public void dodajPunkty(int punkty) {
        this.punktyLojalnosciowe += punkty;
        System.out.println("Dodano punkty. Razem: " + punktyLojalnosciowe);
    }

    // Getter dla downcastingu
    public int getPunktyLojalnosciowe() {
        return punktyLojalnosciowe;
    }
}