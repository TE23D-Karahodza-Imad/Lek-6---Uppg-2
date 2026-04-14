import java.util.ArrayList;

// Klassen Bibliotek har en samling av Böcker (aggregation)
public class Bibliotek {

    private String namn;
    private ArrayList<Bok> böcker; // aggregation: Bibliotek har Böcker

    public Bibliotek(String namn) {
        this.namn = namn;
        this.böcker = new ArrayList<>();
    }

    public void läggTillBok(Bok bok) {
        böcker.add(bok);
    }

    // Sök efter en bok via titel
    public Bok sökBok(String titel) {
        for (Bok b : böcker) {
            if (b.getTitel().equalsIgnoreCase(titel)) {
                return b;
            }
        }
        return null;
    }

    // Beräkna totalt antal sidor i biblioteket
    public int totalaSidor() {
        int summa = 0;
        for (Bok b : böcker) {
            summa += b.getAntalSidor();
        }
        return summa;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Bibliotek: ").append(namn).append("\n");
        sb.append("Böcker:\n");
        for (Bok b : böcker) {
            sb.append("  - ").append(b).append("\n");
        }
        return sb.toString();
    }
}
