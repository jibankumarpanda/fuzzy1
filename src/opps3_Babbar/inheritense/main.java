package opps3_Babbar.inheritense;

public class main {
    public static void main(String[] args) {
        car a = new car ("Maruti", "800", 4, 4, "hard");
      
        System.out.println(a.name);
        a.start_Engine();
        a.stop_Engine();
        a.start_AC();
    }
}
