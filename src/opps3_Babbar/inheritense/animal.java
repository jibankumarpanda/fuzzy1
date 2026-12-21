package opps3_Babbar.inheritense;

public class animal {
    public String name;
    public String Type;
    public String origin;

    public animal(String name, String Type, String origin){
        this.name=name;
        this.Type=Type;
        this.origin=origin;
    }

    public void bark(){
        System.out.println("named dog is barking");
    }
    public void meaow(){
        System.out.println("named cat meaowing i;s ");
    }


    static class dog extends animal{
        public String tail;
        public String colour;
        public String Stay;
    public dog(String name, String Type, String origin,String tail, String colour,String stay){
        super(name,Type,origin);
        super.bark();
        }
    }
    static class cat extends animal{
        public String tail;
        public String colour;
        public String Stay;
     public cat(String name, String Type, String origin,String tail, String colour,String stay){
        super(name,Type,origin);
        super.meaow();
        }
    }
    public static void main(String[] args){
        dog a = new dog("Guddu","Big","Ground","Big black","Black","Home");
        cat b = new cat("Titli","Small","ground","Small white","White","Home");
        System.out.println(a.name);
        a.bark();
        b.meaow();
    }
}
