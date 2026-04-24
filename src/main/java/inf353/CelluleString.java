package inf353;

public class CelluleString {
    public String value;
    public int index;
    public CelluleString next;

    public CelluleString(String value, int index) {
        this.value = value;
        this.index = index;
        next = null;
    }

    public CelluleString(String value, int index, CelluleString next) {
        this(value, index);
        this.next = next;
    }

    public void affecte(String value, int index) {
        this.value = value;
        this.index = index;
    }

    public void afficherCelluleString() {
        System.err.print("Valeur : " + value + " - Index : " + index + "  ->  ");
    }
}