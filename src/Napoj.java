public abstract class Napoj extends Produkt {
    // Pole specyficzne dla napojów
    protected boolean czyGoracy;

    public Napoj(String nazwa, double cena, boolean czyGoracy) {
        super(nazwa, cena); // Wywołanie konstruktora z klasy Produkt
        this.czyGoracy = czyGoracy;
    }

    public boolean isCzyGoracy() {
        return czyGoracy;
    }

    // Nie musimy tu implementować pobierzOpis(), zrobią to klasy konkretne (Kawa)
}