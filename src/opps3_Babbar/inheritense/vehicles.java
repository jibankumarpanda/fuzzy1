package opps3_Babbar.inheritense;

public class vehicles {
    public String name;
    public String model;
    public int noOfTyers;

    public vehicles(){}
    public vehicles(String name,String model,int noOfTyers){
        this.name = name;
        this.model = model;
        this.noOfTyers = noOfTyers;  
    }
    void start_Engine(){
        System.out.println(name + model +" is start");
    }
    void stop_Engine(){
        System.out.println(name + model +" is stopped");
    }

}
