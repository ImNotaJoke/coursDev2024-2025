public class A {
    public String label;

    public A(){
        this.label = "42";
    }

    public A(String label){
        this.label = label;
    }

    public String toString(){
        return "label : " + this.label;
    }

    public static void main(String[] arg){
        A a1 = new A();
        A a2 = new A("a choisir");
        System.out.println(a1 + "   " + a2);
        
    }
    
}
