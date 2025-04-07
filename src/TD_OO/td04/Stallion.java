package TD_OO.td04;

import java.util.ArrayList;

// Q2.2
public class Stallion {
    private final int MAX;
    public ArrayList<Descendant> children;

    public Stallion(int maxValue, Descendant offSpring) {
        this.MAX = maxValue;
        this.children = new ArrayList<Descendant>();
        this.children.add(offSpring);
    }

    public boolean addDescendant(Descendant offSpring) {
        if (this.children.size() < this.MAX) {
            this.children.add(offSpring);
            return true;
        }
        return false;
    }
}
