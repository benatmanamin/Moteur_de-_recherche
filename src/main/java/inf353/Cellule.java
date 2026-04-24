package inf353;

public class Cellule {
    public double value;
    public int index;
    public Cellule next;

    public Cellule(double value, int index) {
        this.value = value;
        this.index = index;
        next = null;
    }

    public Cellule(double value, int index, Cellule next) {
        this(value, index);
        this.next = next;
    }

    public void affecte(double value, int index) {
        this.value = value;
        this.index = index;
    }

    public void afficherCellule() {
        System.err.print("Valeur : " + value + " - Index : " + index + "  ->  ");
    }
}
