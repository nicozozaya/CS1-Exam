public class Greenhouse {
    public String name;
    public boolean sprinklersOn;
    public int numberofFlowers;
    public int randomint;
    public double randomnum;

    public static void main(String[] args) {
        Greenhouse greenhouse= new Greenhouse();
    }
    public Greenhouse(){
        Plant kimPlant = new Plant(3,"orange",true);
        Plant myplant= new Plant(103,"green",false);
        System.out.println("Hello World! Good luck on yur exams!");
name="Planting paramters at the CSG";
sprinklersOn=true;
numberofFlowers=86;

        System.out.println("Welcome to "+name+"! It is "+sprinklersOn+" that the we are watering plants right now. We have "+numberofFlowers+" flowers!");
randomReplant();
veggieoftheday("carrot");
countflowers();
changetemperature();
kimPlant.printInfo();
myplant.printInfo();

    }
    public void randomReplant( ){
      randomint=(int)(Math.random()*16) ;
        System.out.println("We are replanting "+randomint+" vegetables today!");
    }
    public void veggieoftheday(String veggie){
        System.out.println("Today´s chosen veggie is "+veggie+".");

    }
    public void countflowers(){
        for (int x=2;x<=6; x++){

            System.out.println(x);
        }
        System.out.println(" ");//to create distinction between for loops
       for(int x=20;x<111;x=x+30){

           System.out.println(x);
       }
        System.out.println(" ");//to create distinction between for loops
        for ( int x=8; x>=0; x=x-1){
            System.out.print(x+" , ");

        }
    }
    public void changetemperature(){
        randomnum=(double) (Math.random());;
        System.out.println(" ");//create distinction
        if(randomnum<0.25){
            System.out.println("The temperature has decreased by 2 degrees ");

        }
        if(randomnum<0.50 && randomnum>=0.25){
            System.out.println("The temperature has decreased by 1 degree ");

        }
        if(randomnum<0.75 && randomnum>=0.50){
            System.out.println("The temperature has decreased by 1 degree ");

        }
        if(randomnum>=0.75 && randomnum<1){// adding randomnum<1 is redundant but following instructions

            System.out.println("The temperature has increased by 2 degrees ");
        }

    }
}
