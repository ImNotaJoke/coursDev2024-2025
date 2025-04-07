package TD_OO.td04;

import java.util.Arrays;

// Q2.1
public class Mare {
    private static final int MAX = 5;
    public Descendant[] children;

    public Mare() {
        this.children = new Descendant[MAX];
    }

    public boolean addDescendant(Descendant offspring) {
        for (int i = 0; i < MAX; i++) {
            if (this.children[i] == null) {
                this.children[i] = offspring;
                return true;
            }
        }
        return false;
    }

    @Override
    public String toString() {
        return "Mare{" +
                "children=" + Arrays.toString(children) +
                '}';
    }
}
