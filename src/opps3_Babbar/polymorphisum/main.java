package opps3_Babbar.polymorphisum;
public class main{
    public static void main(String[] args){
        Calculator a = new Calculator();
        System.out.println(a.add(1, 2));
        System.out.println(a.add(1, 2, 3));
        System.out.println(a.add(1, 2, 0.5));

        circle c = new circle();
        c.draw();
    }
}