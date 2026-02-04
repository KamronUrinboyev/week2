public class Fuel {
    public static void main(String[] args){
        double distance = 570;
        double fprice = 12500;
        double fkm = 8.5;
        double fneeded = (distance/100)*fkm;
        double cost = fneeded*fprice;
        System.out.print("Distance: "+distance+"\nFuel needed: "+fneeded+"\nTotal cost: "+cost);
    }
}
