package surendra;

public class Interviews{


    public static void main(String[] args){
        Calculator c = (a,b) -> a + b;
        Calculator cc = (a,b) -> a * b;
        System.out.println("ADD:"+c.operate(10, 20));
        System.out.println("Mult:"+ cc.operate(20, 100));
    }
}
