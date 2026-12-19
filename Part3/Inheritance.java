
public class Inheritance {
    public static void main(String[] args){
        VeryAdvCalc c1 = new VeryAdvCalc();
        int r1 = c1.add(5,4);
        int r2 = c1.sub(7,3);
        int r3 = c1.multi(7,3);
        int r4 = c1.div(30,3);
        int r5  = c1.power(4,2);

        System.out.println(r1 + " " + r2 + " " + r3 + " " + r4 + " " + r5);
    
    }
    
}
