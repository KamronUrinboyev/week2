public class Population {
    public static void main(String[] args) {
        int population = 100000;
        int year = 0;

        while (population < 200000) {
            population = population + (int)(population * 0.05);
            year = year + 1;
            System.out.println("Population in year " + year + " is " + population);
        }

        System.out.print("It takes " + year + " years to double.");
    }
}

