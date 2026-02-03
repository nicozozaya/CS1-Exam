public class Plant {
    public int numWeeksOld;
    public String color;
    public boolean isEdible;

    public Plant(int pnumWeeksOld , String pcolor , boolean pisEdible){
       numWeeksOld=pnumWeeksOld;
       color=pcolor;
       isEdible=pisEdible;

    }
    public void printInfo(){

        System.out.println("This plant is "+numWeeksOld+" weeks old and is "+color+ "! It is "+isEdible+" that this plant is edible.");
    }
}
