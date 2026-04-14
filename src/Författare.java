// Klassen Författare representerar en bokförfattare
public class Författare {

    private String namn;
    private String nationalitet;

    public Författare(String namn, String nationalitet) {
        this.namn = namn;
        this.nationalitet = nationalitet;
    }

    public String getNamn() { return namn; }
    public String getNationalitet() { return nationalitet; }

    @Override
    public String toString() {
        return namn + " (" + nationalitet + ")";
    }
}
