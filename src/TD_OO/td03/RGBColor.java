package TD_OO.td03;

public class RGBColor {


    //suplement pour la Q4
    private static final int MAX_VALUE = 255;
    //exo 1 Q1
    private String name;
    private int red;
    private int green;
    private int blue;

    public RGBColor(String name, int red, int green, int blue){
        this.name = name;
        this.red = red;
        this.green = green;
        this.blue = blue;
    }

    //Q2
    public String getName(){
        return this.name;
    }

    public void setName(String name){
        this.name = name;
    }

    //Q3
    public String toString(){
        return this.name + ":R=" + this.red + ",G=" + this.green + ",B=" + this.blue; 
    }


    //Q4
    private static int normalize(int value){
        if (value < 0) return 0;
        if (value > MAX_VALUE) return MAX_VALUE;
        return value;
    }

    RGBColor deepen(int k) {
        return new RGBColor(
                this.name + "*" + k,
                normalize(this.red * k),
                normalize(this.green * k),
                normalize(this.blue * k)
        );
    }
}
