import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

// Uppgift lek 11 uppg 4: Streams (Överkurs)
// Avancerade stream-operationer på listor av objekt

public class App {
    public static void main(String[] args) {

        // Skapa en lista med Produkt-objekt
        List<Produkt> produkter = Arrays.asList(
            new Produkt("Äpple",    "Frukt",      5.0,  50),
            new Produkt("Banan",    "Frukt",      3.5,  80),
            new Produkt("Potatis",  "Grönsak",    8.0,  40),
            new Produkt("Morot",    "Grönsak",    6.5,  60),
            new Produkt("Apelsin", "Frukt",       9.0,  30),
            new Produkt("Broccoli", "Grönsak",   12.0,  20),
            new Produkt("Mango",    "Frukt",      15.0, 15),
            new Produkt("Tomat",    "Grönsak",    7.0,  45)
        );

        System.out.println("=== Stream-operationer (Överkurs) ===\n");

        // 1. filter() - bara frukter
        System.out.println("--- 1. Bara frukter (filter) ---");
        produkter.stream()
            .filter(p -> p.getKategori().equals("Frukt"))
            .forEach(p -> System.out.println("  " + p));

        // 2. sorted() - sortera efter pris (lägst först)
        System.out.println("\n--- 2. Sorterade efter pris (sorted) ---");
        produkter.stream()
            .sorted((a, b) -> Double.compare(a.getPris(), b.getPris()))
            .forEach(p -> System.out.printf("  %-10s %.2f kr%n", p.getNamn(), p.getPris()));

        // 3. mapToDouble + average() - genomsnittspris
        System.out.println("\n--- 3. Genomsnittspris (mapToDouble + average) ---");
        double snittPris = produkter.stream()
            .mapToDouble(Produkt::getPris)
            .average()
            .orElse(0);
        System.out.printf("  Genomsnittspris: %.2f kr%n", snittPris);

        // 4. filter + mapToInt + sum() - totalt antal frukter i lager
        System.out.println("\n--- 4. Totalt antal frukter i lager (filter + mapToInt + sum) ---");
        int totalFrukter = produkter.stream()
            .filter(p -> p.getKategori().equals("Frukt"))
            .mapToInt(Produkt::getAntal)
            .sum();
        System.out.println("  Totalt antal frukter: " + totalFrukter + " st");

        // 5. collect(Collectors.toList()) - samla filtrerade i ny lista
        System.out.println("\n--- 5. Dyra produkter (pris > 8 kr) ---");
        List<Produkt> dyra = produkter.stream()
            .filter(p -> p.getPris() > 8)
            .collect(Collectors.toList());
        dyra.forEach(p -> System.out.println("  " + p));

        // 6. groupingBy() - gruppera per kategori
        System.out.println("\n--- 6. Grupperat per kategori (groupingBy) ---");
        Map<String, List<Produkt>> grupperadeProdukt = produkter.stream()
            .collect(Collectors.groupingBy(Produkt::getKategori));
        for (Map.Entry<String, List<Produkt>> entry : grupperadeProdukt.entrySet()) {
            System.out.println("  " + entry.getKey() + ":");
            entry.getValue().forEach(p -> System.out.println("    - " + p.getNamn()));
        }

        // 7. max() - dyraste produkten
        System.out.println("\n--- 7. Dyraste produkten (max) ---");
        produkter.stream()
            .max((a, b) -> Double.compare(a.getPris(), b.getPris()))
            .ifPresent(p -> System.out.println("  " + p.getNamn() + " - " + p.getPris() + " kr"));

        // 8. count() - antal grönsaker
        System.out.println("\n--- 8. Antal grönsaker (count) ---");
        long antalGrönsaker = produkter.stream()
            .filter(p -> p.getKategori().equals("Grönsak"))
            .count();
        System.out.println("  Antal grönsaker: " + antalGrönsaker);
    }
}
