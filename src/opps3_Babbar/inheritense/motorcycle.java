package opps3_Babbar.inheritense;

public class motorcycle extends vehicles {
   public String handlebarstyle;
   public String suspentiontype;

   motorcycle(String name,String model,int noOfTyers,String handlebarstyle,String suspentiontype){
    super(name,model,noOfTyers);
    this.handlebarstyle=handlebarstyle;
    this.suspentiontype=suspentiontype;
   }

   public void wheelie(){
    System.out.println("doing wheelie");
   }
}
