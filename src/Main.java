import java.util.Collections;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Inicjalizacja kawiarni i danych startowych
        Kawiarnia kawiarnia = new Kawiarnia();
        Scanner scanner = new Scanner(System.in);

        System.out.println("Witamy w systemie " + Kawiarnia.NAZWA_LOKALU);

        boolean dziala = true;

        // Wymóg: Pętla
        while (dziala) {
            System.out.println("\n--- MENU GŁÓWNE ---");
            System.out.println("1. Wyświetl menu (alfabetycznie)");
            System.out.println("2. Wyświetl menu (od najtańszych)");
            System.out.println("3. Sprawdź szczegóły produktów (test rzutowania)");
            System.out.println("4. Zamów produkt");
            System.out.println("5. Wyjście");
            System.out.print("Wybierz opcję: ");

            try {
                String input = scanner.nextLine();
                int wybor = Integer.parseInt(input);

                switch (wybor) {
                    case 1:
                        // Sortowanie Comparable (naturalne - po nazwie)
                        Collections.sort(kawiarnia.getMenu());
                        kawiarnia.wyswietlListe(kawiarnia.getMenu());
                        break;

                    case 2:
                        // Sortowanie Comparator (po cenie)
                        Collections.sort(kawiarnia.getMenu(), new CenaComparator());
                        kawiarnia.wyswietlListe(kawiarnia.getMenu());
                        break;

                    case 3:
                        // Demonstracja Upcasting i Downcasting
                        System.out.println("\n--- ANALIZA PRODUKTÓW ---");
                        for (Produkt p : kawiarnia.getMenu()) {
                            analizujProdukt(p); // Wywołanie metody z dołu
                        }
                        break;

                    case 4:
                        System.out.print("Podaj nazwę produktu: ");
                        String nazwa = scanner.nextLine();
                        // Obsługa własnego wyjątku
                        try {
                            kawiarnia.zamowProdukt(nazwa);
                        } catch (ProduktNiedostepnyException e) {
                            System.out.println("BŁĄD: " + e.getMessage());
                        }
                        break;

                    case 5:
                        dziala = false;
                        System.out.println("Zamykanie systemu...");
                        break;

                    default:
                        System.out.println("Nie ma takiej opcji.");
                }

            } catch (NumberFormatException e) {
                // Wymóg: Obsługa wyjątków standardowych
                System.out.println("Błąd! Wpisz liczbę całkowitą.");
            } catch (Exception e) {
                System.out.println("Wystąpił nieoczekiwany błąd: " + e.getMessage());
            }
        }
        scanner.close();
    }

    // Wymóg: Metoda z upcastingiem i downcastingiem
    // Parametr 'Produkt p' to Upcasting (każda Kawa jest Produktem)
    public static void analizujProdukt(Produkt p) {
        System.out.print("Badam: " + p.getNazwa() + " -> ");

        // Operator instanceof sprawdza typ
        if (p instanceof Kawa) {
            // Downcasting (rzutowanie w dół do konkretnej klasy)
            Kawa k = (Kawa) p;
            if (k.iszMlekiem()) {
                System.out.println("To jest kawa z mlekiem.");
            } else {
                System.out.println("To jest czarna kawa.");
            }
        } else if (p instanceof Ciasto) {
            // Downcasting
            Ciasto c = (Ciasto) p;
            if (c.isWegan()) {
                System.out.println("To jest ciasto wegańskie.");
            } else {
                System.out.println("Ciasto zawiera jajka/mleko.");
            }
        } else {
            System.out.println("Inny typ produktu.");
        }
    }
}