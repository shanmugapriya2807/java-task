class Subscription {
    String name;
    int days;
    int rate;
    String plan;
    Subscription(String name) {
        this.name = name;
        this.days = 7;
        this.rate = 100;
        this.plan = "Normal";
    }
    Subscription(String name, int days) {
        this.name = name;
        this.days = days;
        this.rate = 90;
        this.plan = "Normal";
    }
    Subscription(String name, int days, String plan) {
        this.name = name;
        this.days = days;
        this.plan = plan;

        if (plan.equalsIgnoreCase("Basic")) {
            this.rate = 80;
        } else {
            this.rate = 120;
        }
    }

    int calculateAmount() {
        int total = days * rate;

        if (days > 15) {
            total = total - (total * 10 / 100);
        }

        return total;
    }
}

public class Main {
    public static void main(String[] args) {

        Subscription s1 = new Subscription("Arun");

        Subscription s2 = new Subscription("Meera", 10);

        Subscription s3 = new Subscription("Ravi", 20, "Premium");

        int a1 = s1.calculateAmount();
        int a2 = s2.calculateAmount();
        int a3 = s3.calculateAmount();

        System.out.println("Arun: " + a1);
        System.out.println("Meera: " + a2);
        System.out.println("Ravi: " + a3);

        String highestName;
        int highest;

        if (a1 >= a2 && a1 >= a3) {
            highest = a1;
            highestName = "Arun";
        } else if (a2 >= a1 && a2 >= a3) {
            highest = a2;
            highestName = "Meera";
        } else {
            highest = a3;
            highestName = "Ravi";
        }

        System.out.println("\nHighest Payer: " + highestName);
    }
}