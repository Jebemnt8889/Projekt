public class Ciasto extends Produkt {
    private boolean wegan;
    private double waga; // w gramach

    public Ciasto(String nazwa, double cena, boolean wegan, double waga) {
        super(nazwa, cena);
        this.wegan = wegan;
        this.waga = waga;
    }

    @Override
    public String pobierzOpis() {
        String typ = wegan ? "Wegańskie" : "Tradycyjne";
        return "Ciasto: " + getNazwa() + ", Typ: " + typ + ", Waga: " + waga + "g";
    }

    @Override
    public String toString() {
        return super.getNazwa() + " (" + waga + "g) - " + super.getCena() + " PLN";
    }

    // Getter potrzebny do downcastingu
    public boolean isWegan() {
        return wegan;
    }
}