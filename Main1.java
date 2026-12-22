class Passenger {
    String name;
    int weight;
    String travelClass;
    Passenger(String name) {
        this.name = name;
        this.weight = 15;
        this.travelClass = "Economy";
    }
    Passenger(String name, int weight) {
        this.name = name;
        this.weight = weight;
        this.travelClass = "Economy";
    }
    Passenger(String name, int weight, String travelClass) {
        this.name = name;
        this.weight = weight;
        this.travelClass = travelClass;
    }

    void calculateFee() {
        int freeWeight;
        int rate;

        if (travelClass.equalsIgnoreCase("Economy")) {
            freeWeight = 15;
            rate = 200;
        } else {
            freeWeight = 25;
            rate = 100;
        }

        int fee = 0;

        if (weight > freeWeight) {
            fee = (weight - freeWeight) * rate;
        }

        System.out.println(name + ": " + fee);
    }
}

public class Main1 {
    public static void main(String[] args) {

        Passenger p1 = new Passenger("Arun");

        Passenger p2 = new Passenger("Meera", 20);

        Passenger p3 = new Passenger("Ravi", 30, "Business");

        p1.calculateFee();
        p2.calculateFee();
        p3.calculateFee();
    }
}