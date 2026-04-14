// Uppgift lek 6 uppg 2: UML & Aggregat - Bibliotekssystem
// En Bibliotek har Böcker (aggregation), varje Bok har en Författare

public class App {
    public static void main(String[] args) {

        // Skapa författare
        Författare f1 = new Författare("Astrid Lindgren", "Sverige");
        Författare f2 = new Författare("J.K. Rowling", "Storbritannien");

        // Skapa böcker (varje bok har en författare - aggregation)
        Bok b1 = new Bok("Pippi Långstrump", f1, 1945, 250);
        Bok b2 = new Bok("Emil i Lönneberga", f1, 1963, 180);
        Bok b3 = new Bok("Harry Potter och De Vises Sten", f2, 1997, 320);

        // Skapa ett bibliotek och lägg till böcker
        Bibliotek bibliotek = new Bibliotek("Stadsbiblioteket");
        bibliotek.läggTillBok(b1);
        bibliotek.läggTillBok(b2);
        bibliotek.läggTillBok(b3);

        // Visa biblioteket
        System.out.println(bibliotek);

        // Sök efter en bok
        System.out.println("Söker efter 'Harry Potter och De Vises Sten':");
        Bok hittad = bibliotek.sökBok("Harry Potter och De Vises Sten");
        if (hittad != null) {
            System.out.println("Hittad: " + hittad);
            System.out.println("Skriven av: " + hittad.getFörfattare().getNamn());
        }

        // Visa totalt antal sidor
        System.out.println("\nTotalt antal sidor i biblioteket: " + bibliotek.totalaSidor());
    }
}
