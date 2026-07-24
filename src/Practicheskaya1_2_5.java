public class Practicheskaya1_2_5 {
    public int drawsMonitorsCounter(int monitors, int programmers) {
        return monitors % programmers;
    }
    public double priceCalculation(double price, int count){
        return price * count;
    }
    public static void calcCircleRadius(double area){
        double radius = Math.sqrt(area / Math.PI);
        System.out.printf("%.3f%n", radius);
    }
}