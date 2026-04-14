// Klassen Bok har en Författare (aggregation)
public class Bok {

    private String titel;
    private Författare författare; // aggregation: Bok har-en Författare
    private int utgivningsår;
    private int antalSidor;

    public Bok(String titel, Författare författare, int utgivningsår, int antalSidor) {
        this.titel = titel;
        this.författare = författare;
        this.utgivningsår = utgivningsår;
        this.antalSidor = antalSidor;
    }

    public String getTitel() { return titel; }
    public Författare getFörfattare() { return författare; }
    public int getUtgivningsår() { return utgivningsår; }
    public int getAntalSidor() { return antalSidor; }

    @Override
    public String toString() {
        return "'" + titel + "' av " + författare.getNamn() + " (" + utgivningsår + ", " + antalSidor + " sidor)";
    }
}
