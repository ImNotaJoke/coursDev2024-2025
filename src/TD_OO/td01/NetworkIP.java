package TD_OO.td01;

public class NetworkIP {
    private int dom1;
    private int dom2;
    private int hote1;
    private int hote2;
    
    public NetworkIP(int a, int b, int c, int d) {
        this.dom1 = a;
        this.dom2 = b;
        this.hote1 = c;
        this.hote2 = d;
    }

    String strDom(){
        return this.dom1 + "." + this.dom2 + ".";
    }

    String strHote(){
        return this.hote1 + "."+ this.hote2;
    }

    public String toString(){
        return strDom() + strHote();
    }




    public static void main(String[] args){
        System.out.println(new NetworkIP(198,162,58,46));
    }
    
}
