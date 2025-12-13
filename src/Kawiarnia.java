import java.util.ArrayList;
import java.util.List;

public class Kawiarnia {
    // Wymóg: Pola statyczne
    public static final String NAZWA_LOKALU = "JavaBucks Coffee";
    private static int LICZNIK_ZAMOWIEN = 0;

    // Wymóg: Kolekcje
    private List<Produkt> menu = new ArrayList<>();
    private List<Osoba> personel = new ArrayList<>();

    public Kawiarnia() {
        // Tu dodaj przykładowe dane, żeby spełnić wymóg "2 obiekty każdej klasy"
        menu.add(new Kawa("Espresso", 12.0, false, Rozmiar.MALA));
        menu.add(new Kawa("Latte", 18.5, true, Rozmiar.DUZA));
        menu.add(new Ciasto("Sernik", 15.0, true, 150.0)); // Zakładając, że masz klasę Ciasto
    }

    public List<Produkt> getMenu() { return menu; }

    // Wymóg: Metoda generyczna (może wyświetlać listę produktów albo listę pracowników)
    public <T> void wyswietlListe(List<T> lista) {
        if (lista.isEmpty()) {
            System.out.println("Lista jest pusta.");
            return;
        }
        for (T element : lista) {
            System.out.println(element.toString());
        }
    }

    public void zamowProdukt(String nazwa) throws ProduktNiedostepnyException {
        boolean znaleziono = false;
        for (Produkt p : menu) {
            if (p.getNazwa().equalsIgnoreCase(nazwa)) {
                System.out.println("Zamówiono: " + p.getNazwa());
                LICZNIK_ZAMOWIEN++;
                znaleziono = true;
                break;
            }
        }
        if (!znaleziono) {
            // Rzucenie wyjątku
            throw new ProduktNiedostepnyException("Nie mamy produktu: " + nazwa);
        }
    }
}