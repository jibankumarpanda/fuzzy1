package opps3_Babbar.inheritense;

public class car extends vehicles {
    public int noOfDoors;
    public String transmissionType;


public car(String name,String model,int noOfTyers,int noOfDoors,String transmissionType){
   super(name, model, noOfTyers);
   this.noOfDoors = noOfDoors;
   this.transmissionType = transmissionType;
   super.start_Engine();
    }

public void start_AC(){
    System.out.println("Start the AC");
    }
}
