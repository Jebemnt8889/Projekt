public class Barista extends Osoba {
    private int stazPracy; // w latach

    public Barista(String imie, String nazwisko, int stazPracy) {
        super(imie, nazwisko);
        this.stazPracy = stazPracy;
    }

    @Override
    public void przedstawSie() {
        System.out.println("Cześć, jestem " + imie + " i parzę kawę od " + stazPracy + " lat.");
    }

    public void przygotujZamowienie() {
        System.out.println(imie + " uruchamia ekspres...");
    }
}