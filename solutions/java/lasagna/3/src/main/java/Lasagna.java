public class Lasagna {
    public int expectedMinutesInOven(){
        return 40;
    }

    public int remainingMinutesInOven(int x){
        int a = expectedMinutesInOven(); 
        return a - x;
    }

    public int preparationTimeInMinutes(int x){
        return 2*x;
    }

    public int totalTimeInMinutes(int x,int y){
        int a = preparationTimeInMinutes(x);
        return a+y;
    }
}
