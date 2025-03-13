package TD_OO.td04;
import java.util.ArrayList;

public class Mare {
    private final int MAX;
    public ArrayList<Descendant> children;

    public Mare(Descendant offSpring){
        this.MAX = 5;
        this.children = new ArrayList<Descendant>();
        this.children.add(offSpring);
    }

    public boolean addDescendant(Descendant offSpring){
        if(this.children.size() < this.MAX){
            this.children.add(offSpring);
            return true;
        }
        return false;
    }
}
